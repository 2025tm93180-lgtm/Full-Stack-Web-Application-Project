package com.acadence.backend.main.repository;
import com.acadence.backend.main.model.StudyLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface StudyLogRepository extends JpaRepository<StudyLog, Long> {





    List<StudyLog> findByUserId(Long userId);

}