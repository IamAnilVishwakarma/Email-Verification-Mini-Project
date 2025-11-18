package com.springboot.security.interview.data;

import com.springboot.security.interview.model.InterviewQuestion;

import java.util.ArrayList;
import java.util.List;

/**
 * Sample interview questions commonly asked in Java Spring Boot interviews
 * Based on common patterns from mock interview videos
 */
public class SampleQuestions {
    
    public static List<InterviewQuestion> getSampleQuestions() {
        List<InterviewQuestion> questions = new ArrayList<>();
        
        // Core Java Questions
        questions.add(createQuestion(
            "What is the difference between JDK, JRE, and JVM?",
            "Core Java", "EASY", 1, "Fresher-2 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the four pillars of OOP (Object-Oriented Programming).",
            "OOP Concepts", "EASY", 1, "Fresher-2 Years"
        ));
        
        questions.add(createQuestion(
            "What is the difference between abstract class and interface?",
            "OOP Concepts", "MEDIUM", 2, "1-3 Years"
        ));
        
        questions.add(createQuestion(
            "Explain method overloading and method overriding with examples.",
            "OOP Concepts", "MEDIUM", 2, "1-3 Years"
        ));
        
        questions.add(createQuestion(
            "What is the difference between == and equals() method in Java?",
            "Core Java", "EASY", 3, "Fresher-2 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the concept of immutability in Java. How do you create an immutable class?",
            "Core Java", "MEDIUM", 4, "2-4 Years"
        ));
        
        // Collections Framework
        questions.add(createQuestion(
            "What is the difference between ArrayList and LinkedList?",
            "Collections Framework", "MEDIUM", 5, "1-3 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the difference between HashMap and ConcurrentHashMap.",
            "Collections Framework", "MEDIUM", 6, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is the difference between HashSet, LinkedHashSet, and TreeSet?",
            "Collections Framework", "MEDIUM", 7, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "How does HashMap work internally in Java?",
            "Collections Framework", "HARD", 8, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "What is the fail-fast and fail-safe iterator in Java?",
            "Collections Framework", "MEDIUM", 9, "2-4 Years"
        ));
        
        // Multithreading
        questions.add(createQuestion(
            "What is the difference between process and thread?",
            "Multithreading & Concurrency", "EASY", 10, "1-3 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the difference between synchronized method and synchronized block.",
            "Multithreading & Concurrency", "MEDIUM", 11, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is the difference between wait() and sleep() methods?",
            "Multithreading & Concurrency", "MEDIUM", 12, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the concept of thread pool and ExecutorService.",
            "Multithreading & Concurrency", "HARD", 13, "3-5 Years"
        ));
        
        // Java 8+ Features
        questions.add(createQuestion(
            "What are the new features introduced in Java 8?",
            "Java 8+ Features", "MEDIUM", 14, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain lambda expressions with examples.",
            "Lambda Expressions", "MEDIUM", 15, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is a functional interface? Give examples.",
            "Java 8+ Features", "MEDIUM", 16, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the Stream API and its advantages.",
            "Streams API", "MEDIUM", 17, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is the difference between map() and flatMap() in Stream API?",
            "Streams API", "HARD", 18, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "Explain Optional class and its use cases.",
            "Java 8+ Features", "MEDIUM", 19, "2-4 Years"
        ));
        
        // Spring Core
        questions.add(createQuestion(
            "What is Spring Framework and what are its advantages?",
            "Spring Core", "EASY", 20, "1-3 Years"
        ));
        
        questions.add(createQuestion(
            "Explain Dependency Injection and Inversion of Control (IoC).",
            "Dependency Injection & IoC", "MEDIUM", 21, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What are the different types of dependency injection in Spring?",
            "Dependency Injection & IoC", "MEDIUM", 22, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the Spring Bean lifecycle.",
            "Spring Core", "HARD", 23, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "What is the difference between BeanFactory and ApplicationContext?",
            "Spring Core", "MEDIUM", 24, "2-4 Years"
        ));
        
        // Spring Boot
        questions.add(createQuestion(
            "What is Spring Boot and how is it different from Spring Framework?",
            "Spring Boot", "EASY", 25, "1-3 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the concept of auto-configuration in Spring Boot.",
            "Auto Configuration", "MEDIUM", 26, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What are Spring Boot starters? Give examples.",
            "Spring Boot Starters", "EASY", 27, "1-3 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the @SpringBootApplication annotation.",
            "Spring Annotations", "MEDIUM", 28, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is the purpose of application.properties or application.yml file?",
            "Application Properties", "EASY", 29, "1-3 Years"
        ));
        
        questions.add(createQuestion(
            "How do you configure multiple profiles in Spring Boot?",
            "Spring Configuration", "MEDIUM", 30, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is Spring Boot Actuator and what are its uses?",
            "Spring Boot Actuator", "MEDIUM", 31, "2-4 Years"
        ));
        
        // Spring Annotations
        questions.add(createQuestion(
            "Explain the difference between @Component, @Service, @Repository, and @Controller.",
            "Spring Annotations", "MEDIUM", 32, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is the difference between @Autowired and @Inject?",
            "Spring Annotations", "MEDIUM", 33, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain @Qualifier annotation with an example.",
            "Spring Annotations", "MEDIUM", 34, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is the difference between @RequestMapping and @GetMapping/@PostMapping?",
            "Spring Annotations", "EASY", 35, "1-3 Years"
        ));
        
        // REST API
        questions.add(createQuestion(
            "What is REST and what are RESTful web services?",
            "REST API", "EASY", 36, "1-3 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the different HTTP methods (GET, POST, PUT, DELETE, PATCH).",
            "HTTP Methods", "EASY", 37, "1-3 Years"
        ));
        
        questions.add(createQuestion(
            "What is the difference between PUT and PATCH?",
            "HTTP Methods", "MEDIUM", 38, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the difference between @RestController and @Controller.",
            "REST Controllers", "MEDIUM", 39, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is @ResponseBody and @RequestBody annotation?",
            "Spring Annotations", "MEDIUM", 40, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "How do you handle exceptions in Spring Boot REST API?",
            "REST API", "MEDIUM", 41, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is @ControllerAdvice and @ExceptionHandler?",
            "REST API", "MEDIUM", 42, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "How do you implement validation in Spring Boot REST API?",
            "REST API", "MEDIUM", 43, "2-4 Years"
        ));
        
        // Spring Data JPA
        questions.add(createQuestion(
            "What is JPA and what is the difference between JPA and Hibernate?",
            "JPA", "MEDIUM", 44, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the difference between CrudRepository, JpaRepository, and PagingAndSortingRepository.",
            "Spring Data JPA", "MEDIUM", 45, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What are the different types of relationships in JPA (OneToOne, OneToMany, ManyToOne, ManyToMany)?",
            "JPA", "MEDIUM", 46, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the concept of lazy loading and eager loading in Hibernate.",
            "Hibernate", "MEDIUM", 47, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is the N+1 problem in Hibernate and how do you solve it?",
            "Hibernate", "HARD", 48, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the difference between save() and saveAndFlush() methods.",
            "Spring Data JPA", "MEDIUM", 49, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is the difference between @Entity and @Table annotations?",
            "JPA", "EASY", 50, "1-3 Years"
        ));
        
        // Transactions
        questions.add(createQuestion(
            "Explain the @Transactional annotation and its properties.",
            "Transactions", "MEDIUM", 51, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What are the different transaction propagation levels in Spring?",
            "Transactions", "HARD", 52, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "What is the difference between ACID properties?",
            "Database Concepts", "MEDIUM", 53, "2-4 Years"
        ));
        
        // Microservices
        questions.add(createQuestion(
            "What are microservices and what are their advantages?",
            "Microservices Architecture", "MEDIUM", 54, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the difference between monolithic and microservices architecture.",
            "Microservices Architecture", "MEDIUM", 55, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is service discovery and how does it work? (Eureka)",
            "Service Discovery", "MEDIUM", 56, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "Explain API Gateway and its role in microservices.",
            "API Gateway", "MEDIUM", 57, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "What is Circuit Breaker pattern? Explain with Hystrix or Resilience4j.",
            "Circuit Breaker", "HARD", 58, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "How do microservices communicate with each other?",
            "Microservices Communication", "MEDIUM", 59, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "What is the difference between synchronous and asynchronous communication?",
            "Microservices Communication", "MEDIUM", 60, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain load balancing in microservices (Ribbon, Spring Cloud LoadBalancer).",
            "Load Balancing", "MEDIUM", 61, "3-5 Years"
        ));
        
        // Spring Security
        questions.add(createQuestion(
            "What is Spring Security and why is it used?",
            "Spring Security", "EASY", 62, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the difference between authentication and authorization.",
            "Authentication", "EASY", 63, "1-3 Years"
        ));
        
        questions.add(createQuestion(
            "How do you implement JWT authentication in Spring Boot?",
            "JWT", "HARD", 64, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "What is OAuth2 and how does it work?",
            "OAuth2", "HARD", 23, "4-6 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the concept of CORS and how to configure it in Spring Boot.",
            "Spring Security", "MEDIUM", 6, "2-4 Years"
        ));
        
        // Testing
        questions.add(createQuestion(
            "What is the difference between unit testing and integration testing?",
            "Unit Testing", "EASY", 8, "1-3 Years"
        ));
        
        questions.add(createQuestion(
            "How do you write unit tests in Spring Boot using JUnit and Mockito?",
            "JUnit", "MEDIUM", 10, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain @Mock, @InjectMocks, and @MockBean annotations.",
            "Mockito", "MEDIUM", 13, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "How do you test REST APIs in Spring Boot?",
            "Integration Testing", "MEDIUM", 17, "2-4 Years"
        ));
        
        // Design Patterns
        questions.add(createQuestion(
            "Explain Singleton design pattern and how Spring implements it.",
            "Design Patterns", "MEDIUM", 20, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is Factory design pattern? Give an example.",
            "Design Patterns", "MEDIUM", 22, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the Builder design pattern.",
            "Design Patterns", "MEDIUM", 25, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What are SOLID principles? Explain each one.",
            "SOLID Principles", "HARD", 29, "3-5 Years"
        ));
        
        // Caching
        questions.add(createQuestion(
            "What is caching and why is it important?",
            "Caching", "EASY", 32, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "How do you implement caching in Spring Boot?",
            "Caching", "MEDIUM", 35, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain @Cacheable, @CachePut, and @CacheEvict annotations.",
            "Caching", "MEDIUM", 38, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is Redis and how do you integrate it with Spring Boot?",
            "Redis", "MEDIUM", 41, "3-5 Years"
        ));
        
        // Message Queues
        questions.add(createQuestion(
            "What is Apache Kafka and what are its use cases?",
            "Kafka", "MEDIUM", 44, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the difference between RabbitMQ and Kafka.",
            "Message Queues", "MEDIUM", 47, "3-5 Years"
        ));
        
        // DevOps
        questions.add(createQuestion(
            "What is Docker and how do you containerize a Spring Boot application?",
            "Docker", "MEDIUM", 50, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the difference between Maven and Gradle.",
            "Maven", "EASY", 53, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "What is CI/CD and what tools have you used?",
            "CI/CD", "MEDIUM", 56, "3-5 Years"
        ));
        
        // Scenario-Based
        questions.add(createQuestion(
            "How would you design a URL shortener service like bit.ly?",
            "System Design", "HARD", 33, "4-6 Years"
        ));
        
        questions.add(createQuestion(
            "How do you handle high traffic and scalability in your application?",
            "Scenario Based Questions", "HARD", 18, "4-6 Years"
        ));
        
        questions.add(createQuestion(
            "Explain how you would implement a rate limiter.",
            "Scenario Based Questions", "HARD", 26, "4-6 Years"
        ));
        
        questions.add(createQuestion(
            "How do you handle database connection pooling?",
            "Database Concepts", "MEDIUM", 7, "3-5 Years"
        ));
        
        questions.add(createQuestion(
            "What strategies do you use for database optimization?",
            "Database Concepts", "HARD", 11, "4-6 Years"
        ));
        
        // Logging
        questions.add(createQuestion(
            "What logging frameworks have you used in Spring Boot?",
            "Logging", "EASY", 15, "2-4 Years"
        ));
        
        questions.add(createQuestion(
            "Explain the different log levels (TRACE, DEBUG, INFO, WARN, ERROR).",
            "Logging", "EASY", 19, "1-3 Years"
        ));
        
        return questions;
    }
    
    private static InterviewQuestion createQuestion(String question, String topic, 
                                                   String difficulty, Integer videoNumber, 
                                                   String experienceLevel) {
        InterviewQuestion q = new InterviewQuestion();
        q.setQuestion(question);
        q.setTopic(topic);
        q.setDifficulty(difficulty);
        q.setVideoNumber(videoNumber);
        q.setExperienceLevel(experienceLevel);
        return q;
    }
}
