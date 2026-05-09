package com.acadence.backend.main.controller;


import com.acadence.backend.main.model.StudyLog;
import com.acadence.backend.main.service.StudyLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/study-log")
@CrossOrigin
public class StudyLogController {

    @Autowired
    private StudyLogService studyLogService;

    @PostMapping
    public StudyLog addLog(@RequestBody StudyLog log) {
        return studyLogService.addLog(log);
    }

    @GetMapping("/user/{userId}")
    public List<StudyLog> getLogs(@PathVariable Long userId) {
        return studyLogService.getLogsByUser(userId);
    }
}
