package com.springboot.security.interview;

import com.springboot.security.interview.data.SampleQuestions;
import com.springboot.security.interview.model.InterviewQuestion;
import com.springboot.security.interview.service.InterviewQuestionService;
import com.springboot.security.interview.util.ReportGenerator;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Main application to manage Java Spring Boot interview questions
 * from the YouTube playlist: https://www.youtube.com/playlist?list=PLW44Ou4bcDZEQ-zH9JnnV9eHpd-6UYfTN
 */
public class InterviewQuestionManager {
    
    private static final InterviewQuestionService questionService = new InterviewQuestionService();
    private static final ReportGenerator reportGenerator = new ReportGenerator(questionService);
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(100));
        System.out.println("JAVA SPRING BOOT INTERVIEW QUESTION MANAGER");
        System.out.println("Playlist: https://www.youtube.com/playlist?list=PLW44Ou4bcDZEQ-zH9JnnV9eHpd-6UYfTN");
        System.out.println("=".repeat(100) + "\n");
        
        // Load sample questions
        loadSampleQuestions();
        
        // Show menu
        boolean running = true;
        while (running) {
            showMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    addNewQuestion();
                    break;
                case 2:
                    viewAllQuestions();
                    break;
                case 3:
                    viewQuestionsByTopic();
                    break;
                case 4:
                    searchQuestions();
                    break;
                case 5:
                    showStatistics();
                    break;
                case 6:
                    generateReports();
                    break;
                case 7:
                    viewTopics();
                    break;
                case 8:
                    running = false;
                    System.out.println("\n✅ Thank you for using Interview Question Manager!");
                    break;
                default:
                    System.out.println("\n❌ Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    private static void loadSampleQuestions() {
        System.out.println("📚 Loading sample questions...");
        List<InterviewQuestion> sampleQuestions = SampleQuestions.getSampleQuestions();
        List<InterviewQuestion> added = questionService.addQuestions(sampleQuestions);
        System.out.println("✅ Loaded " + added.size() + " unique questions (duplicates removed)\n");
    }
    
    private static void showMenu() {
        System.out.println("\n" + "-".repeat(100));
        System.out.println("MENU:");
        System.out.println("1. Add New Question");
        System.out.println("2. View All Questions");
        System.out.println("3. View Questions by Topic");
        System.out.println("4. Search Questions");
        System.out.println("5. Show Statistics");
        System.out.println("6. Generate Reports");
        System.out.println("7. View All Topics");
        System.out.println("8. Exit");
        System.out.println("-".repeat(100));
        System.out.print("Enter your choice: ");
    }
    
    private static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void addNewQuestion() {
        System.out.println("\n--- ADD NEW QUESTION ---");
        
        System.out.print("Enter question: ");
        String question = scanner.nextLine();
        
        System.out.print("Enter topic: ");
        String topic = scanner.nextLine();
        
        System.out.print("Enter difficulty (EASY/MEDIUM/HARD): ");
        String difficulty = scanner.nextLine().toUpperCase();
        
        System.out.print("Enter video number: ");
        int videoNumber = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Enter experience level (e.g., 2-4 Years): ");
        String experienceLevel = scanner.nextLine();
        
        InterviewQuestion newQuestion = new InterviewQuestion(
            question, topic, difficulty, videoNumber, experienceLevel
        );
        
        InterviewQuestion added = questionService.addQuestion(newQuestion);
        if (added != null) {
            System.out.println("✅ Question added successfully!");
        } else {
            System.out.println("⚠️  Duplicate question detected. Not added.");
        }
    }
    
    private static void viewAllQuestions() {
        System.out.println("\n--- ALL QUESTIONS ---");
        List<InterviewQuestion> questions = questionService.getAllQuestions();
        
        if (questions.isEmpty()) {
            System.out.println("No questions found.");
            return;
        }
        
        int count = 1;
        for (InterviewQuestion q : questions) {
            System.out.println("\n" + count + ". " + q.getQuestion());
            System.out.println("   Topic: " + q.getTopic() + " | Difficulty: " + q.getDifficulty() + 
                             " | Experience: " + q.getExperienceLevel() + " | Video: #" + q.getVideoNumber());
            count++;
        }
        
        System.out.println("\nTotal: " + questions.size() + " questions");
    }
    
    private static void viewQuestionsByTopic() {
        System.out.println("\n--- QUESTIONS BY TOPIC ---");
        System.out.print("Enter topic name: ");
        String topic = scanner.nextLine();
        
        List<InterviewQuestion> questions = questionService.getQuestionsByTopic(topic);
        
        if (questions.isEmpty()) {
            System.out.println("No questions found for topic: " + topic);
            return;
        }
        
        System.out.println("\nFound " + questions.size() + " questions for topic: " + topic);
        int count = 1;
        for (InterviewQuestion q : questions) {
            System.out.println("\n" + count + ". " + q.getQuestion());
            System.out.println("   Difficulty: " + q.getDifficulty() + 
                             " | Experience: " + q.getExperienceLevel() + 
                             " | Video: #" + q.getVideoNumber());
            count++;
        }
    }
    
    private static void searchQuestions() {
        System.out.println("\n--- SEARCH QUESTIONS ---");
        System.out.print("Enter search keyword: ");
        String keyword = scanner.nextLine();
        
        List<InterviewQuestion> results = questionService.searchQuestions(keyword);
        
        if (results.isEmpty()) {
            System.out.println("No questions found matching: " + keyword);
            return;
        }
        
        System.out.println("\nFound " + results.size() + " questions matching: " + keyword);
        int count = 1;
        for (InterviewQuestion q : results) {
            System.out.println("\n" + count + ". " + q.getQuestion());
            System.out.println("   Topic: " + q.getTopic() + " | Difficulty: " + q.getDifficulty() + 
                             " | Experience: " + q.getExperienceLevel() + " | Video: #" + q.getVideoNumber());
            count++;
        }
    }
    
    private static void showStatistics() {
        System.out.println("\n--- STATISTICS ---");
        reportGenerator.generateConsoleReport();
    }
    
    private static void generateReports() {
        System.out.println("\n--- GENERATE REPORTS ---");
        System.out.println("1. Console Report");
        System.out.println("2. Markdown Report");
        System.out.println("3. Text Report");
        System.out.println("4. All Reports");
        System.out.print("Enter your choice: ");
        
        int choice = getChoice();
        
        try {
            switch (choice) {
                case 1:
                    reportGenerator.generateConsoleReport();
                    break;
                case 2:
                    reportGenerator.generateMarkdownReport("interview_questions_report.md");
                    break;
                case 3:
                    reportGenerator.generateTextReport("interview_questions_report.txt");
                    break;
                case 4:
                    reportGenerator.generateConsoleReport();
                    reportGenerator.generateMarkdownReport("interview_questions_report.md");
                    reportGenerator.generateTextReport("interview_questions_report.txt");
                    System.out.println("\n✅ All reports generated successfully!");
                    break;
                default:
                    System.out.println("❌ Invalid choice.");
            }
        } catch (IOException e) {
            System.out.println("❌ Error generating report: " + e.getMessage());
        }
    }
    
    private static void viewTopics() {
        System.out.println("\n--- ALL TOPICS ---");
        var topics = questionService.getAllTopics();
        
        if (topics.isEmpty()) {
            System.out.println("No topics found.");
            return;
        }
        
        System.out.println("\nTotal Topics: " + topics.size());
        System.out.println("-".repeat(100));
        
        int count = 1;
        for (String topic : topics) {
            List<InterviewQuestion> questions = questionService.getQuestionsByTopic(topic);
            System.out.println(count + ". " + topic + " (" + questions.size() + " questions)");
            count++;
        }
    }
}
