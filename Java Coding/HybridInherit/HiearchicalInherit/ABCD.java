package HiearchicalInherit;

class A {
    void A1(){
        System.out.println("A");
    }
}

class B extends A{
    void B1(){
        System.out.println("B");
    }
}

class C extends A{
    void C1(){
        System.out.println("C");
    }
}

class D extends A{
    void D1(){
        System.out.println("D");
    }
}

public class ABCD {
    static void main(String[] args) {
        D d = new D();
        d.A1();
        //obj.B1();
       // obj.C1();
        d.D1();

        B b = new B();
        b.A1();
        b.B1();

    }
}