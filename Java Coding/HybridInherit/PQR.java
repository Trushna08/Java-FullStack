package HybridInherit;

class P {
    void P1(){
        System.out.println("P"); //1 method
    }
}

class Q extends P{
    void Q1(){
        System.out.println("Q");  //2 method
    }
}

class R extends P{
    void R1(){
        System.out.println("R");  //3 method
    }
}

class S extends R{
    void S1(){
        System.out.println("S");  //4 method
    }
}

public class PQR{
    static void main(String[] args) {
        S obj = new S();
        obj.R1();
        obj.P1();
        obj.S1();


        Q obj1 = new Q();
        obj1.P1();
        obj1.Q1();
    }
}