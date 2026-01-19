package MultilevelInherit;

 class Bird {
    void sound(){
        System.out.println("Birds chirping");
    }
}

class parrot extends Bird{
    void creeping(){
        System.out.println("Creeping Move");
    }
}

class Macaw extends parrot{
    void fly(){
        System.out.println("Fly");
    }
}

public class Birds{
    static void main(String[] args) {
        Macaw m = new Macaw();
        m.sound();
        m.creeping();
        m.fly();
    }

}
