package growth.forward.JobApplicationManager.controller;


import growth.forward.JobApplicationManager.dto.JobApplicationDto;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/jobapplication")
public class JobApplicationController {

    @PostMapping(consumes = "multipart/form-data")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String jobPost(@ModelAttribute JobApplicationDto req){
        MultipartFile resume=req.getResume();
        String documentID = java.util.UUID.randomUUID().toString();
        return documentID;
    }
}
