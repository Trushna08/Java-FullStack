package HiearchicalInherit;

public class School {
    void Principal(){
        System.out.println("Manage");
    }
}

class Teacher extends School{
    void Teach(){
        System.out.println("Teacher");
    }
}

class Student extends School{
    void study(){
        System.out.println("Study");
    }
}

class Info{
    static void main(String[] args) {
        Student s = new Student();
        s.Principal();
        s.study();


        Teacher t = new Teacher();
        t.Principal();
        t.Teach();

        School s1 = new School();
        s1.Principal();
    }
}