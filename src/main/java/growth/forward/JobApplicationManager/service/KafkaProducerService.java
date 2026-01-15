package growth.forward.JobApplicationManager.service;

import growth.forward.JobApplicationManager.dto.EventDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    private KafkaTemplate<String, EventDTO> kafkaTemplate;

    @Value("${kafka.topic.document-uploaded}")
    private String topic;

    public KafkaProducerService(KafkaTemplate<String, EventDTO> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(EventDTO eventDTO){
        kafkaTemplate.send(topic,eventDTO.getDocumentId(),eventDTO);
    }
}
