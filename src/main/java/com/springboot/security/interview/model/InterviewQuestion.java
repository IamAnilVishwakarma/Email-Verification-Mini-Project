package com.springboot.security.interview.model;

import java.util.Objects;

/**
 * Represents an interview question from the Java Spring Boot Mock Interview playlist
 */
public class InterviewQuestion {
    
    private Long id;
    private String question;
    private String topic;
    private String difficulty; // EASY, MEDIUM, HARD
    private Integer videoNumber;
    private String videoTitle;
    private String experienceLevel;
    private String answer;
    
    public InterviewQuestion() {
    }
    
    public InterviewQuestion(String question, String topic, String difficulty, 
                           Integer videoNumber, String experienceLevel) {
        this.question = question;
        this.topic = topic;
        this.difficulty = difficulty;
        this.videoNumber = videoNumber;
        this.experienceLevel = experienceLevel;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getQuestion() {
        return question;
    }
    
    public void setQuestion(String question) {
        this.question = question;
    }
    
    public String getTopic() {
        return topic;
    }
    
    public void setTopic(String topic) {
        this.topic = topic;
    }
    
    public String getDifficulty() {
        return difficulty;
    }
    
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
    
    public Integer getVideoNumber() {
        return videoNumber;
    }
    
    public void setVideoNumber(Integer videoNumber) {
        this.videoNumber = videoNumber;
    }
    
    public String getVideoTitle() {
        return videoTitle;
    }
    
    public void setVideoTitle(String videoTitle) {
        this.videoTitle = videoTitle;
    }
    
    public String getExperienceLevel() {
        return experienceLevel;
    }
    
    public void setExperienceLevel(String experienceLevel) {
        this.experienceLevel = experienceLevel;
    }
    
    public String getAnswer() {
        return answer;
    }
    
    public void setAnswer(String answer) {
        this.answer = answer;
    }
    
    /**
     * Normalize question text for duplicate detection
     */
    public String getNormalizedQuestion() {
        return question.toLowerCase()
                .replaceAll("[^a-z0-9\\s]", "")
                .replaceAll("\\s+", " ")
                .trim();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        InterviewQuestion that = (InterviewQuestion) o;
        return Objects.equals(getNormalizedQuestion(), that.getNormalizedQuestion());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(getNormalizedQuestion());
    }
    
    @Override
    public String toString() {
        return "InterviewQuestion{" +
                "question='" + question + '\'' +
                ", topic='" + topic + '\'' +
                ", difficulty='" + difficulty + '\'' +
                ", videoNumber=" + videoNumber +
                ", experienceLevel='" + experienceLevel + '\'' +
                '}';
    }
}
