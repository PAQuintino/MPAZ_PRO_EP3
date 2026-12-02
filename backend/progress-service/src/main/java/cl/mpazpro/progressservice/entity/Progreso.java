package cl.mpazpro.progressservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "progresos")
public class Progreso {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long studentId;
    private Long activityId;
    private int correctAnswers;
    private int totalQuestions;
    public Progreso() {}
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public Long getActivityId() { return activityId; }
    public void setActivityId(Long activityId) { this.activityId = activityId; }
    public int getCorrectAnswers() { return correctAnswers; }
    public void setCorrectAnswers(int correctAnswers) { this.correctAnswers = Math.max(0, correctAnswers); }
    public int getTotalQuestions() { return totalQuestions; }
    public void setTotalQuestions(int totalQuestions) { this.totalQuestions = Math.max(0, totalQuestions); }
    public Long getId() { return id; }
}
