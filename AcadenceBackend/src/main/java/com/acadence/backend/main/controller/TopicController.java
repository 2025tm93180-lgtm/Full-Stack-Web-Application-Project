package com.acadence.backend.main.controller;

import com.acadence.backend.main.model.Topic;
import com.acadence.backend.main.service.TopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topics")
@CrossOrigin
public class TopicController {

    @Autowired
    private TopicService topicService;

    @PostMapping
    public Topic addTopic(@RequestBody Topic topic,
                          @RequestParam String role) {
        if (!"ADMIN".equals(role)) {
            throw new RuntimeException("Only ADMIN can create topic");
        }
        return topicService.addTopic(topic);
    }

    @GetMapping("/subject/{subjectId}")
    public List<Topic> getTopicsBySubject(@PathVariable Long subjectId) {
        return topicService.getTopicsBySubjectId(subjectId);
    }

    @GetMapping
    public List<Topic> getAllTopics() {
        return topicService.getAllTopics();
    }

    @PutMapping("/{id}/status")
    public Topic updateStatus(@PathVariable Long id,
                              @RequestParam String status) {
        return topicService.updateStatus(id, status);
    }
    @Autowired
    private com.acadence.backend.main.service.FileStorageService fileStorageService;

    @PostMapping("/{id}/upload-materials")
    public Topic uploadMaterials(@PathVariable Long id,
                                 @RequestParam(value = "video", required = false) org.springframework.web.multipart.MultipartFile video,
                                 @RequestParam(value = "notes", required = false) org.springframework.web.multipart.MultipartFile notes,
                                 @RequestParam String role) {
        if (!"ADMIN".equals(role)) {
            throw new RuntimeException("Only ADMIN can upload materials");
        }
        
        Topic topic = topicService.getTopicById(id);
        
        if (video != null && !video.isEmpty()) {
            String videoUrl = fileStorageService.storeFile(video, "videos");
            topic.setVideoUrl("http://localhost:8080" + videoUrl);
        }
        
        if (notes != null && !notes.isEmpty()) {
            String notesUrl = fileStorageService.storeFile(notes, "notes");
            topic.setNotesUrl("http://localhost:8080" + notesUrl);
        }
        
        return topicService.saveTopic(topic);
    }
}
