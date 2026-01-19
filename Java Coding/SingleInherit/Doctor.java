package SingleInherit;

class Hospital {
    void Nurse() {
        System.out.println("Visit People");
    }
}

class Patient extends Hospital {
    void Treatment() {
        System.out.println("Patient Treatment");
    }
}

public class Doctor {
    static void main(String[] args) {
        Patient P = new Patient();
        P.Nurse();
        P.Treatment();
    }
}
