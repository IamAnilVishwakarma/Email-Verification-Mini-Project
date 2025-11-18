package com.springboot.security.interview.util;

import com.springboot.security.interview.model.InterviewQuestion;
import com.springboot.security.interview.service.InterviewQuestionService;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 * Utility class to generate topic-wise reports of interview questions
 */
public class ReportGenerator {
    
    private final InterviewQuestionService questionService;
    
    public ReportGenerator(InterviewQuestionService questionService) {
        this.questionService = questionService;
    }
    
    /**
     * Generate a comprehensive topic-wise report to console
     */
    public void generateConsoleReport() {
        System.out.println("\n" + "=".repeat(100));
        System.out.println("JAVA SPRING BOOT MOCK INTERVIEW QUESTIONS - TOPIC-WISE REPORT");
        System.out.println("Playlist: https://www.youtube.com/playlist?list=PLW44Ou4bcDZEQ-zH9JnnV9eHpd-6UYfTN");
        System.out.println("Generated: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("=".repeat(100));
        
        // Statistics
        Map<String, Object> stats = questionService.getStatistics();
        System.out.println("\n📊 STATISTICS:");
        System.out.println("   Total Questions: " + stats.get("totalQuestions"));
        System.out.println("   Total Topics: " + stats.get("totalTopics"));
        
        @SuppressWarnings("unchecked")
        Map<String, Long> byDifficulty = (Map<String, Long>) stats.get("byDifficulty");
        System.out.println("\n   By Difficulty:");
        byDifficulty.forEach((difficulty, count) -> 
            System.out.println("      " + difficulty + ": " + count));
        
        // Questions by topic
        Map<String, List<InterviewQuestion>> questionsByTopic = questionService.getQuestionsGroupedByTopic();
        
        System.out.println("\n" + "=".repeat(100));
        System.out.println("QUESTIONS BY TOPIC");
        System.out.println("=".repeat(100));
        
        int topicNumber = 1;
        for (Map.Entry<String, List<InterviewQuestion>> entry : questionsByTopic.entrySet()) {
            String topic = entry.getKey();
            List<InterviewQuestion> questions = entry.getValue();
            
            System.out.println("\n" + topicNumber + ". " + topic.toUpperCase());
            System.out.println("   (" + questions.size() + " questions)");
            System.out.println("   " + "-".repeat(90));
            
            int questionNumber = 1;
            for (InterviewQuestion question : questions) {
                System.out.println("\n   " + topicNumber + "." + questionNumber + " " + question.getQuestion());
                System.out.println("       Difficulty: " + question.getDifficulty() + 
                                 " | Experience: " + question.getExperienceLevel() +
                                 " | Video: #" + question.getVideoNumber());
                questionNumber++;
            }
            
            topicNumber++;
        }
        
        System.out.println("\n" + "=".repeat(100));
        System.out.println("END OF REPORT");
        System.out.println("=".repeat(100) + "\n");
    }
    
    /**
     * Generate a markdown report file
     */
    public void generateMarkdownReport(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("# Java Spring Boot Mock Interview Questions - Topic-Wise Report");
            writer.println();
            writer.println("**Playlist:** [Java Springboot Mock Interviews](https://www.youtube.com/playlist?list=PLW44Ou4bcDZEQ-zH9JnnV9eHpd-6UYfTN)");
            writer.println();
            writer.println("**Generated:** " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            writer.println();
            writer.println("---");
            writer.println();
            
            // Statistics
            Map<String, Object> stats = questionService.getStatistics();
            writer.println("## 📊 Statistics");
            writer.println();
            writer.println("- **Total Questions:** " + stats.get("totalQuestions"));
            writer.println("- **Total Topics:** " + stats.get("totalTopics"));
            writer.println();
            
            @SuppressWarnings("unchecked")
            Map<String, Long> byDifficulty = (Map<String, Long>) stats.get("byDifficulty");
            writer.println("### By Difficulty");
            writer.println();
            byDifficulty.forEach((difficulty, count) -> 
                writer.println("- **" + difficulty + ":** " + count));
            writer.println();
            
            @SuppressWarnings("unchecked")
            Map<String, Long> byTopic = (Map<String, Long>) stats.get("byTopic");
            writer.println("### By Topic");
            writer.println();
            byTopic.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .forEach(entry -> 
                    writer.println("- **" + entry.getKey() + ":** " + entry.getValue()));
            writer.println();
            
            writer.println("---");
            writer.println();
            
            // Questions by topic
            Map<String, List<InterviewQuestion>> questionsByTopic = questionService.getQuestionsGroupedByTopic();
            
            writer.println("## 📚 Questions by Topic");
            writer.println();
            
            int topicNumber = 1;
            for (Map.Entry<String, List<InterviewQuestion>> entry : questionsByTopic.entrySet()) {
                String topic = entry.getKey();
                List<InterviewQuestion> questions = entry.getValue();
                
                writer.println("### " + topicNumber + ". " + topic);
                writer.println();
                writer.println("*Total: " + questions.size() + " questions*");
                writer.println();
                
                int questionNumber = 1;
                for (InterviewQuestion question : questions) {
                    writer.println("**" + topicNumber + "." + questionNumber + "** " + question.getQuestion());
                    writer.println();
                    writer.println("- **Difficulty:** " + question.getDifficulty());
                    writer.println("- **Experience Level:** " + question.getExperienceLevel());
                    writer.println("- **Video:** [#" + question.getVideoNumber() + 
                                 "](https://www.youtube.com/watch?v=VIDEO_ID&list=PLW44Ou4bcDZEQ-zH9JnnV9eHpd-6UYfTN)");
                    writer.println();
                    questionNumber++;
                }
                
                writer.println("---");
                writer.println();
                topicNumber++;
            }
            
            writer.println("## 📝 Notes");
            writer.println();
            writer.println("- Questions are automatically deduplicated based on normalized text");
            writer.println("- Video links need to be updated with actual video IDs");
            writer.println("- This report can be regenerated as you add more questions");
            writer.println();
        }
        
        System.out.println("✅ Markdown report generated: " + filename);
    }
    
    /**
     * Generate a simple text report
     */
    public void generateTextReport(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("JAVA SPRING BOOT MOCK INTERVIEW QUESTIONS - TOPIC-WISE REPORT");
            writer.println("Playlist: https://www.youtube.com/playlist?list=PLW44Ou4bcDZEQ-zH9JnnV9eHpd-6UYfTN");
            writer.println("Generated: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            writer.println("=".repeat(100));
            writer.println();
            
            Map<String, List<InterviewQuestion>> questionsByTopic = questionService.getQuestionsGroupedByTopic();
            
            int topicNumber = 1;
            for (Map.Entry<String, List<InterviewQuestion>> entry : questionsByTopic.entrySet()) {
                String topic = entry.getKey();
                List<InterviewQuestion> questions = entry.getValue();
                
                writer.println(topicNumber + ". " + topic.toUpperCase() + " (" + questions.size() + " questions)");
                writer.println("-".repeat(100));
                
                int questionNumber = 1;
                for (InterviewQuestion question : questions) {
                    writer.println();
                    writer.println("   " + topicNumber + "." + questionNumber + " " + question.getQuestion());
                    writer.println("       [" + question.getDifficulty() + " | " + 
                                 question.getExperienceLevel() + " | Video #" + 
                                 question.getVideoNumber() + "]");
                    questionNumber++;
                }
                
                writer.println();
                writer.println();
                topicNumber++;
            }
        }
        
        System.out.println("✅ Text report generated: " + filename);
    }
}
