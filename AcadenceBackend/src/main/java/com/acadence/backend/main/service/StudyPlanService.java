package com.acadence.backend.main.service;
import com.acadence.backend.main.model.StudyPlan;
import com.acadence.backend.main.repository.StudyPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
@Service
public class StudyPlanService {
    @Autowired private StudyPlanRepository repo;
    public StudyPlan generatePlan(Long userId, Long courseId, LocalDate targetDate, int dailyHours) {
        String json = "[{\"day\":\"Mon\",\"date\":\"12\",\"title\":\"Assigned Topics\",\"hours\":2,\"priority\":\"High Priority\"}]";
        StudyPlan plan = new StudyPlan(null, userId, courseId, targetDate, dailyHours, json);
        return repo.save(plan);
    }
    public StudyPlan getPlanForUser(Long userId) {
        return repo.findFirstByUserIdOrderByTargetDateDesc(userId);
    }
}