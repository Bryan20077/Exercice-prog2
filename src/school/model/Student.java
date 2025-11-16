package school.model;

import java.time.LocalDate;

public class Student extends Person {
    private String group;
    private Tutor tutor;

    public Student(int id, String nom, String prenom, LocalDate dateNaissance,
                   String email, String telephone, String group, Tutor tutor) {
        super(id, nom, prenom, dateNaissance, email, telephone);
        this.group = group;
        this.tutor = tutor;
    }
}

