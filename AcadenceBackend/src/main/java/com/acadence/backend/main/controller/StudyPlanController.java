package com.acadence.backend.main.controller;
import com.acadence.backend.main.model.StudyPlan;
import com.acadence.backend.main.service.StudyPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.Map;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
@RestController
@RequestMapping("/study-plan")
@CrossOrigin
public class StudyPlanController {
    @Autowired private StudyPlanService studyPlanService;
    @PostMapping("/generate")
    public Object generatePlan(@RequestBody Map<String, String> payload) throws Exception {
        Long userId = Long.valueOf(payload.get("userId"));
        Long courseId = Long.valueOf(payload.get("courseId"));
        int dailyHours = Integer.parseInt(payload.get("dailyHours"));
        LocalDate date = LocalDate.parse(payload.get("targetDate"));
        StudyPlan plan = studyPlanService.generatePlan(userId, courseId, date, dailyHours);
        ObjectMapper mapper = new ObjectMapper();
        List<Map<String, Object>> details = mapper.readValue(plan.getPlanDetails(), List.class);
        return Map.of("id", plan.getId(), "userId", plan.getUserId(), "courseId", plan.getCourseId(), 
                      "targetDate", plan.getTargetDate(), "dailyHours", plan.getDailyHours(), "planDetails", details);
    }
    @GetMapping("/user/{userId}")
    public Object getPlan(@PathVariable Long userId) throws Exception {
        StudyPlan plan = studyPlanService.getPlanForUser(userId);
        if (plan == null) return null;
        ObjectMapper mapper = new ObjectMapper();
        List<Map<String, Object>> details = mapper.readValue(plan.getPlanDetails(), List.class);
        return Map.of("id", plan.getId(), "userId", plan.getUserId(), "courseId", plan.getCourseId(), 
                      "targetDate", plan.getTargetDate(), "dailyHours", plan.getDailyHours(), "planDetails", details);
    }
}