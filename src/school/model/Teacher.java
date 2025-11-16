package school.model;

import java.time.LocalDate;

public class Teacher extends Person {
    private String speciality;

    public Teacher(int id, String nom, String prenom, LocalDate dateNaissance,
                   String email, String telephone, String speciality) {
        super(id, nom, prenom, dateNaissance, email, telephone);
        this.speciality = speciality;
    }
}

