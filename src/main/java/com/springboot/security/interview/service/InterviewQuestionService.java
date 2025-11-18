package com.springboot.security.interview.service;

import com.springboot.security.interview.model.InterviewQuestion;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service to manage interview questions with deduplication and organization
 */
@Service
public class InterviewQuestionService {
    
    private final List<InterviewQuestion> questions = new ArrayList<>();
    private Long nextId = 1L;
    
    /**
     * Add a new question (with automatic deduplication)
     */
    public InterviewQuestion addQuestion(InterviewQuestion question) {
        // Check for duplicates
        if (isDuplicate(question)) {
            System.out.println("Duplicate question detected: " + question.getQuestion());
            return null;
        }
        
        question.setId(nextId++);
        questions.add(question);
        return question;
    }
    
    /**
     * Add multiple questions at once
     */
    public List<InterviewQuestion> addQuestions(List<InterviewQuestion> newQuestions) {
        List<InterviewQuestion> added = new ArrayList<>();
        for (InterviewQuestion question : newQuestions) {
            InterviewQuestion addedQuestion = addQuestion(question);
            if (addedQuestion != null) {
                added.add(addedQuestion);
            }
        }
        return added;
    }
    
    /**
     * Check if a question is a duplicate
     */
    private boolean isDuplicate(InterviewQuestion newQuestion) {
        return questions.stream()
                .anyMatch(existing -> existing.equals(newQuestion));
    }
    
    /**
     * Get all questions
     */
    public List<InterviewQuestion> getAllQuestions() {
        return new ArrayList<>(questions);
    }
    
    /**
     * Get questions by topic
     */
    public List<InterviewQuestion> getQuestionsByTopic(String topic) {
        return questions.stream()
                .filter(q -> q.getTopic().equalsIgnoreCase(topic))
                .collect(Collectors.toList());
    }
    
    /**
     * Get questions by difficulty
     */
    public List<InterviewQuestion> getQuestionsByDifficulty(String difficulty) {
        return questions.stream()
                .filter(q -> q.getDifficulty().equalsIgnoreCase(difficulty))
                .collect(Collectors.toList());
    }
    
    /**
     * Get questions by video number
     */
    public List<InterviewQuestion> getQuestionsByVideo(Integer videoNumber) {
        return questions.stream()
                .filter(q -> q.getVideoNumber().equals(videoNumber))
                .collect(Collectors.toList());
    }
    
    /**
     * Get questions by experience level
     */
    public List<InterviewQuestion> getQuestionsByExperience(String experienceLevel) {
        return questions.stream()
                .filter(q -> q.getExperienceLevel().contains(experienceLevel))
                .collect(Collectors.toList());
    }
    
    /**
     * Get all unique topics
     */
    public Set<String> getAllTopics() {
        return questions.stream()
                .map(InterviewQuestion::getTopic)
                .collect(Collectors.toCollection(TreeSet::new));
    }
    
    /**
     * Get questions grouped by topic
     */
    public Map<String, List<InterviewQuestion>> getQuestionsGroupedByTopic() {
        return questions.stream()
                .collect(Collectors.groupingBy(
                        InterviewQuestion::getTopic,
                        TreeMap::new,
                        Collectors.toList()
                ));
    }
    
    /**
     * Get statistics
     */
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalQuestions", questions.size());
        stats.put("totalTopics", getAllTopics().size());
        
        // Count by difficulty
        Map<String, Long> byDifficulty = questions.stream()
                .collect(Collectors.groupingBy(
                        InterviewQuestion::getDifficulty,
                        Collectors.counting()
                ));
        stats.put("byDifficulty", byDifficulty);
        
        // Count by topic
        Map<String, Long> byTopic = questions.stream()
                .collect(Collectors.groupingBy(
                        InterviewQuestion::getTopic,
                        Collectors.counting()
                ));
        stats.put("byTopic", byTopic);
        
        return stats;
    }
    
    /**
     * Search questions by keyword
     */
    public List<InterviewQuestion> searchQuestions(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return questions.stream()
                .filter(q -> q.getQuestion().toLowerCase().contains(lowerKeyword) ||
                           (q.getAnswer() != null && q.getAnswer().toLowerCase().contains(lowerKeyword)))
                .collect(Collectors.toList());
    }
    
    /**
     * Clear all questions
     */
    public void clearAll() {
        questions.clear();
        nextId = 1L;
    }
    
    /**
     * Get total count
     */
    public int getTotalCount() {
        return questions.size();
    }
}
