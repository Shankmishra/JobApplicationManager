package growth.forward.JobApplicationManager.controller;


import growth.forward.JobApplicationManager.dto.EventDTO;
import growth.forward.JobApplicationManager.dto.JobApplicationDto;
import growth.forward.JobApplicationManager.service.KafkaProducerService;
import io.minio.*;
import io.minio.errors.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;

@RestController
@RequestMapping("/jobapplication")
public class JobApplicationController {

    private MinioClient minioclient;

    private KafkaProducerService kafkaProducerService;

    public JobApplicationController(MinioClient minioclient,KafkaProducerService kafkaProducerService) {
        this.minioclient = minioclient;
        this.kafkaProducerService=kafkaProducerService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> jobPost(@ModelAttribute JobApplicationDto req) throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        try {
            MultipartFile resume = req.getResume();
            String documentID = java.util.UUID.randomUUID().toString();
            String objectKey = documentID;
            boolean exists = minioclient.bucketExists(BucketExistsArgs.builder().bucket("jobapplications").build());
            if (!exists) {
                minioclient.makeBucket(MakeBucketArgs.builder().bucket("jobapplications").build());
            }
//        if(exists){
//           minioclient.statObject(
//                   StatObjectArgs.builder().bucket("jobapplications").object(objectKey).build());
//        }
            minioclient.putObject(PutObjectArgs.builder().bucket("jobapplications").object(objectKey).stream(resume.getInputStream(), resume.getSize(), -1).contentType(resume.getContentType()).build());
            EventDTO ev = new EventDTO();
            ev.setBucket("jobapplications");
            ev.setDocumentId(documentID);
            ev.setContentType(resume.getContentType());
            ev.setEventType("Document_Uploaded");
            ev.setTimeStamp(Instant.now());
            ev.setObjectKey(objectKey);
            kafkaProducerService.publish(ev);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(documentID);
        } catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Upload Failed"+e.getMessage());
        }
    }
}
