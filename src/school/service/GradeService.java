package school.service;

import school.model.*;

import java.time.Instant;
import java.util.List;

public class GradeService {

    private List<Grade> allGrades;

    public GradeService(List<Grade> allGrades) {
        this.allGrades = allGrades;
    }

    public double getExamGrade(Exam exam, Student student, Instant t) {
        return allGrades.stream()
                .filter(g -> g.getExam().equals(exam)
                        && g.getStudent().equals(student))
                .findFirst()
                .map(g -> g.getValueAt(t))
                .orElseThrow(() -> new RuntimeException("Grade not found"));
    }

    public double getCourseGrade(Course course, Student student, Instant t) {
        double sum = allGrades.stream()
                .filter(g -> g.getExam().getCourse().equals(course)
                        && g.getStudent().equals(student))
                .mapToDouble(g -> g.getValueAt(t) * g.getExam().getCoefficient())
                .sum();

        double coef = allGrades.stream()
                .filter(g -> g.getExam().getCourse().equals(course)
                        && g.getStudent().equals(student))
                .mapToDouble(g -> g.getExam().getCoefficient())
                .sum();

        return sum / coef;
    }
}
