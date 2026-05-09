package com.acadence.backend.main.repository;
import com.acadence.backend.main.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {


    List<Question> findByTopicId(Long topicId);




}