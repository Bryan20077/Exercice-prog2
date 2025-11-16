package school.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Grade {

    private Student student;
    private Exam exam;

    private double initialValue;
    private Instant initialTimestamp;

    public static class GradeChange {
        public double newValue;
        public Instant timestamp;
        public String reason;

        public GradeChange(double newValue, Instant timestamp, String reason) {
            this.newValue = newValue;
            this.timestamp = timestamp;
            this.reason = reason;
        }
    }

    private List<GradeChange> history = new ArrayList<>();

    public Grade(Student student, Exam exam, double initialValue, Instant initialTimestamp) {
        this.student = student;
        this.exam = exam;
        this.initialValue = initialValue;
        this.initialTimestamp = initialTimestamp;
    }

    public void addChange(double newValue, Instant timestamp, String reason) {
        history.add(new GradeChange(newValue, timestamp, reason));
    }

    public double getValueAt(Instant t) {
        double value = initialValue;
        for (GradeChange c : history) {
            if (c.timestamp.isBefore(t)) {
                value = c.newValue;
            }
        }
        return value;
    }

    public Exam getExam() { return exam; }
    public Student getStudent() { return student; }
}
