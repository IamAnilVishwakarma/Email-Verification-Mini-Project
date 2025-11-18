package com.springboot.security.interview.model;

/**
 * Enum representing different topics covered in Java Spring Boot interviews
 */
public enum Topic {
    // Core Java Topics
    CORE_JAVA("Core Java"),
    OOP_CONCEPTS("OOP Concepts"),
    COLLECTIONS("Collections Framework"),
    MULTITHREADING("Multithreading & Concurrency"),
    EXCEPTION_HANDLING("Exception Handling"),
    JAVA_8_FEATURES("Java 8+ Features"),
    STREAMS_API("Streams API"),
    LAMBDA_EXPRESSIONS("Lambda Expressions"),
    
    // Spring Framework Topics
    SPRING_CORE("Spring Core"),
    SPRING_BOOT("Spring Boot"),
    DEPENDENCY_INJECTION("Dependency Injection & IoC"),
    SPRING_ANNOTATIONS("Spring Annotations"),
    SPRING_CONFIGURATION("Spring Configuration"),
    
    // Spring Boot Specific
    SPRING_BOOT_STARTERS("Spring Boot Starters"),
    AUTO_CONFIGURATION("Auto Configuration"),
    SPRING_BOOT_ACTUATOR("Spring Boot Actuator"),
    SPRING_BOOT_PROPERTIES("Application Properties"),
    
    // Web & REST
    SPRING_MVC("Spring MVC"),
    REST_API("REST API"),
    RESTFUL_WEB_SERVICES("RESTful Web Services"),
    HTTP_METHODS("HTTP Methods"),
    REST_CONTROLLERS("REST Controllers"),
    
    // Data & Database
    SPRING_DATA_JPA("Spring Data JPA"),
    HIBERNATE("Hibernate"),
    JPA("JPA"),
    DATABASE_CONCEPTS("Database Concepts"),
    MYSQL("MySQL"),
    TRANSACTIONS("Transactions"),
    
    // Microservices
    MICROSERVICES("Microservices Architecture"),
    MICROSERVICES_COMMUNICATION("Microservices Communication"),
    SERVICE_DISCOVERY("Service Discovery"),
    API_GATEWAY("API Gateway"),
    CIRCUIT_BREAKER("Circuit Breaker"),
    LOAD_BALANCING("Load Balancing"),
    
    // Security
    SPRING_SECURITY("Spring Security"),
    AUTHENTICATION("Authentication"),
    AUTHORIZATION("Authorization"),
    JWT("JWT"),
    OAUTH2("OAuth2"),
    
    // Testing
    UNIT_TESTING("Unit Testing"),
    JUNIT("JUnit"),
    MOCKITO("Mockito"),
    INTEGRATION_TESTING("Integration Testing"),
    
    // Design Patterns
    DESIGN_PATTERNS("Design Patterns"),
    SOLID_PRINCIPLES("SOLID Principles"),
    
    // DevOps & Tools
    MAVEN("Maven"),
    GRADLE("Gradle"),
    DOCKER("Docker"),
    KUBERNETES("Kubernetes"),
    CI_CD("CI/CD"),
    
    // Others
    LOGGING("Logging"),
    CACHING("Caching"),
    MESSAGE_QUEUES("Message Queues"),
    KAFKA("Kafka"),
    REDIS("Redis"),
    SCENARIO_BASED("Scenario Based Questions"),
    CODING_PROBLEMS("Coding Problems"),
    SYSTEM_DESIGN("System Design"),
    PROJECT_DISCUSSION("Project Discussion"),
    BEHAVIORAL("Behavioral Questions");
    
    private final String displayName;
    
    Topic(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}
