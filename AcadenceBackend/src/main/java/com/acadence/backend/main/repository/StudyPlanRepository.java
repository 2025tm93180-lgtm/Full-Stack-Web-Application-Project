package com.acadence.backend.main.repository;
import com.acadence.backend.main.model.StudyPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface StudyPlanRepository extends JpaRepository<StudyPlan, Long> {




    StudyPlan findFirstByUserIdOrderByTargetDateDesc(Long userId);


}