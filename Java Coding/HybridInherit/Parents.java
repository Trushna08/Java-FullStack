package HybridInherit;

 class GrandParents {
     void GP(){
         System.out.println("Grand parents");
     }
}

class Parent extends GrandParents{
     void P(){
         System.out.println("Parents");
     }
}

class Child1 extends Parent{
     void child1(){
         System.out.println("Child1");
     }
}

class Child2 extends Parent{
     void child2(){
         System.out.println("Child2");
     }
}

public class Parents{
    static void main(String[] args) {
        Child2 c2 = new Child2();
        c2.GP();
        c2.P();
        c2.child2();

        Child1 c1 = new Child1();
        c1.GP();
        c1.P();
        c1.child1();

        Parent p = new Parent();
        p.GP();
        p.P();

        GrandParents gp = new GrandParents();
        gp.GP();
    }
}