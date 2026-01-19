package SingleInherit;

 public class Animal {
    void eat(){
        System.out.println("Eat");
    }
}

class Dog extends Animal{
    void walk(){
        System.out.println("Walk");
    }
}

 class Main{
   public static void main(String[] args) {
        Dog d =new Dog();
        d.eat();
        d.walk();
    }
}