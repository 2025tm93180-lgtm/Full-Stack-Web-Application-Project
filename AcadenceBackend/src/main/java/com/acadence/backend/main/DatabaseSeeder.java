package com.acadence.backend.main;

import com.acadence.backend.main.model.*;
import com.acadence.backend.main.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DatabaseSeeder implements CommandLineRunner {
    @Autowired UserRepository uRepo;
    @Autowired CourseRepository cRepo;
    @Autowired SubjectRepository sRepo;
    @Autowired TopicRepository tRepo;
    @Autowired QuestionRepository qRepo;
    @Autowired QuizResultRepository qrRepo;
    @Autowired StudyPlanRepository spRepo;
    
    @Override
    public void run(String... args) throws Exception {
        // Clear all to ensure fresh seed with new schema/content
        spRepo.deleteAll();
        qrRepo.deleteAll();
        qRepo.deleteAll();
        tRepo.deleteAll();
        sRepo.deleteAll();
        cRepo.deleteAll();
        uRepo.deleteAll();
        
        // 1. Teachers / Admins
        User profSarah = uRepo.save(new User(null, "Prof. Sarah Miller", "sarah@acadence.com", "password", "ADMIN", 
            "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=400&h=400&fit=crop", 
            "Senior Full Stack Architect with 12+ years of experience in distributed systems and React ecosystem.", 
            "Lead Instructor", "Full Stack Development"));
            
        User drJames = uRepo.save(new User(null, "Dr. James Wilson", "james@acadence.com", "password", "ADMIN", 
            "https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=400&h=400&fit=crop", 
            "Ph.D. in Computer Science, specializing in Machine Learning and Big Data analytics.", 
            "Head of Data Science", "Artificial Intelligence"));

        User adminUser = uRepo.save(new User(null, "Admin System", "admin@acadence.com", "password", "ADMIN", null, "System Administrator", "Platform Manager", "IT Infrastructure"));
        
        // 2. Students
        User john = uRepo.save(new User(null, "John Doe", "john@student.com", "password", "STUDENT", null, null, null, null));
        User alice = uRepo.save(new User(null, "Alice Smith", "alice@student.com", "password", "STUDENT", null, null, null, null));
        User bob = uRepo.save(new User(null, "Bob Johnson", "bob@student.com", "password", "STUDENT", null, null, null, null));
        User emma = uRepo.save(new User(null, "Emma Wilson", "emma@student.com", "password", "STUDENT", null, null, null, null));
        User david = uRepo.save(new User(null, "David Brown", "david@student.com", "password", "STUDENT", null, null, null, null));
        
        // 3. Courses
        Course c1 = cRepo.save(new Course(null, "Full Stack Web Development", "Master React, Spring Boot, and Databases.", profSarah.getId(), "/images/courses/fullstack.png"));
        Course c2 = cRepo.save(new Course(null, "Data Science & Machine Learning", "Python, Pandas, Scikit-learn and AI.", drJames.getId(), "/images/courses/datascience.png"));
        Course c3 = cRepo.save(new Course(null, "Cloud Computing Architecture", "AWS, Azure, and DevOps CI/CD pipelines.", adminUser.getId(), "/images/courses/cloud.png"));
        Course c4 = cRepo.save(new Course(null, "Cybersecurity Fundamentals", "Network security, cryptography, and ethical hacking.", adminUser.getId(), "/images/courses/cybersecurity.png"));
        Course c5 = cRepo.save(new Course(null, "Mobile App Development", "Flutter, React Native, and Android Studio.", profSarah.getId(), "/images/courses/mobile.png"));
        
        // 4. Subjects
        Subject s1 = sRepo.save(new Subject(null, "React.js Frontend", c1.getId()));
        Subject s2 = sRepo.save(new Subject(null, "Java Spring Boot Backend", c1.getId()));
        Subject s3 = sRepo.save(new Subject(null, "Python Data Analysis", c2.getId()));
        Subject s4 = sRepo.save(new Subject(null, "AWS Infrastructure", c3.getId()));
        Subject s5 = sRepo.save(new Subject(null, "Network Security", c4.getId()));
        
        // 5. Topics
        // React.js Frontend Topics
        Topic t1 = tRepo.save(new Topic(null, "Components & Props", s1.getId(), "COMPLETED", "https://www.youtube.com/watch?v=Y2hgEGPzTZY", null));
        Topic t2 = tRepo.save(new Topic(null, "State & Hooks", s1.getId(), "COMPLETED", "https://www.youtube.com/watch?v=O6P86uwfdR0", null));
        Topic t3 = tRepo.save(new Topic(null, "React Router", s1.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=Ul3y1LXxzdU", null));
        Topic t10 = tRepo.save(new Topic(null, "Context API", s1.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=5LrDIWkK_Bc", null));
        Topic t11 = tRepo.save(new Topic(null, "Redux Toolkit", s1.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=iBUJVy8phis", null));

        // Java Spring Boot Topics
        Topic t4 = tRepo.save(new Topic(null, "REST APIs & Controllers", s2.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=Ke5a2v32-I4", null));
        Topic t5 = tRepo.save(new Topic(null, "Spring Data JPA", s2.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=8SGI_WEzVug", null));
        Topic t12 = tRepo.save(new Topic(null, "Spring Security", s2.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=caCJAJC41Rk", null));
        Topic t13 = tRepo.save(new Topic(null, "Microservices with Spring Cloud", s2.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=mS0v9_ZpC0Q", null));

        // Data Analysis Topics
        Topic t6 = tRepo.save(new Topic(null, "Pandas DataFrames", s3.getId(), "COMPLETED", "https://www.youtube.com/watch?v=vmEHCJofslg", null));
        Topic t7 = tRepo.save(new Topic(null, "Matplotlib Visualization", s3.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=UO98lJQ3QGI", null));
        Topic t14 = tRepo.save(new Topic(null, "NumPy Arrays", s3.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=QUT1VHiLmmI", null));
        Topic t15 = tRepo.save(new Topic(null, "Scikit-Learn Regression", s3.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=0Lt9w-RO8_w", null));

        // AWS Topics
        Topic t8 = tRepo.save(new Topic(null, "EC2 & S3 Basics", s4.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=Z3OQTlNCRzw", null));
        Topic t16 = tRepo.save(new Topic(null, "AWS Lambda & Serverless", s4.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=eOBq_Rz_hXo", null));

        // Security Topics
        Topic t9 = tRepo.save(new Topic(null, "Cryptography Basics", s5.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=jhXCTbFnK8o", null));
        Topic t17 = tRepo.save(new Topic(null, "Ethical Hacking Intro", s5.getId(), "NOT_STARTED", "https://www.youtube.com/watch?v=f9mKsh_9v-k", null));

        // 6. Questions
        // Topic 1: Components
        qRepo.save(new Question(null, t1.getId(), "What is a functional component?", "A Java class", "A JavaScript function", "An HTML tag", "A CSS class", "B"));
        qRepo.save(new Question(null, t1.getId(), "How do you pass data from parent to child?", "States", "Context API", "Props", "Links", "C"));
        qRepo.save(new Question(null, t1.getId(), "What is JSX?", "JavaScript XML", "Java Syntax Extension", "JSON XML", "JavaScript X", "A"));
        
        // Topic 2: Hooks
        qRepo.save(new Question(null, t2.getId(), "Which hook manages local state?", "useEffect", "useContext", "useState", "useReducer", "C"));
        qRepo.save(new Question(null, t2.getId(), "Can you use hooks inside a class component?", "Yes, always", "No, only functional", "Sometimes", "With HOCs", "B"));
        qRepo.save(new Question(null, t2.getId(), "What does useEffect do?", "Manages state", "Handles side effects", "Creates contexts", "Renders UI", "B"));
        
        // Topic 4: REST APIs
        qRepo.save(new Question(null, t4.getId(), "What annotation maps HTTP GET requests?", "@PostMapping", "@RequestMapping", "@GetMapping", "@PutMapping", "C"));
        qRepo.save(new Question(null, t4.getId(), "Which annotation makes a class a REST controller?", "@Controller", "@RestController", "@Service", "@Component", "B"));
        
        // Topic 6: Pandas
        qRepo.save(new Question(null, t6.getId(), "What is a Series in Pandas?", "1D Array", "2D Table", "3D Cube", "A graph", "A"));
        qRepo.save(new Question(null, t6.getId(), "How do you read a CSV file?", "pd.read_csv()", "pd.open()", "pd.load()", "pd.fetch()", "A"));

        // 7. Quiz Results
        qrRepo.save(new QuizResult(null, john.getId(), t1.getId(), 3, 3));
        qrRepo.save(new QuizResult(null, john.getId(), t2.getId(), 2, 3));
        qrRepo.save(new QuizResult(null, john.getId(), t6.getId(), 2, 2));
        qrRepo.save(new QuizResult(null, alice.getId(), t1.getId(), 3, 3));
        qrRepo.save(new QuizResult(null, alice.getId(), t2.getId(), 3, 3));
        qrRepo.save(new QuizResult(null, bob.getId(), t1.getId(), 1, 3));
        qrRepo.save(new QuizResult(null, emma.getId(), t1.getId(), 2, 3));

        // 8. Study Plans
        String planJson = "[{\"day\":\"Mon\",\"date\":\"12\",\"title\":\"Components & Props\",\"hours\":2,\"priority\":\"High Priority\"}," +
                          "{\"day\":\"Tue\",\"date\":\"13\",\"title\":\"State & Hooks\",\"hours\":2,\"priority\":\"Medium\"}," +
                          "{\"day\":\"Wed\",\"date\":\"14\",\"title\":\"React Router\",\"hours\":2,\"priority\":\"Low\"}," +
                          "{\"day\":\"Thu\",\"date\":\"15\",\"title\":\"REST APIs\",\"hours\":3,\"priority\":\"High Priority\"}]";
                          
        spRepo.save(new StudyPlan(null, john.getId(), c1.getId(), LocalDate.now().plusDays(14), 2, planJson));
    }
}