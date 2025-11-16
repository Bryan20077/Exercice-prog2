package school;

import school.model.*;
import school.service.GradeService;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        Tutor tutor = new Tutor(1, "Lita", "Kely",
                LocalDate.of(1987, 2, 10),
                "lita.kely@example.com", "0345264875",
                "Tuteur légal");

        Student s1 = new Student(2, "Ramora", "Favoris",
                LocalDate.of(2007, 6, 15),
                "ramora.favori@example.com", "0324584584",
                "K3", tutor);

        Teacher t1 = new Teacher(3, "Rasamoely", "Bryan",
                LocalDate.of(1995, 3, 12),
                "bryan.rasamoely@example.com", "03456789123",
                "Back-end");

        Course prog2 = new Course(10, "PROG2", 8, t1);

        Exam exam1 = new Exam(50, "Examen PROG2 - Partiel 1",
                prog2, Instant.parse("2026-01-05T10:00:00Z"), 2);

        Exam exam2 = new Exam(51, "Examen PROG2 - Final",
                prog2, Instant.parse("2025-12-18T14:00:00Z"), 3);

        List<Grade> grades = new ArrayList<>();
        Grade g1 = new Grade(s1, exam1, 10, Instant.parse("2026-01-11T12:00:00Z"));
        Grade g2 = new Grade(s1, exam2, 15, Instant.parse("2025-12-11T12:00:00Z"));

        grades.add(g1);
        grades.add(g2);

        GradeService service = new GradeService(grades);

        Instant t = Instant.parse("2025-11-18T00:00:00Z");

        System.out.println("Note examen 1 : " +
                service.getExamGrade(exam1, s1, t));

        System.out.println("Note finale PROG2 : " +
                service.getCourseGrade(prog2, s1, t));
    }
}
