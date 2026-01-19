package HybridInherit;

public class Maths {
    void add(int a, int b){
        System.out.println("Addition:"+ (a+b));
    }
}

class Multiply extends Maths{
    void mul(int a, int b){
        System.out.println("Multiplications:"+ (a*b));
    }
}

class Division extends Multiply{
    void div(int a, int b){
        System.out.println("Division:"+ (a/b));
    }
}

class Comb extends Multiply{
    void com(int a,int b){
        System.out.println("Combination:"+ (a));
    }
}


class Mat{
    static void main(String[] args) {
        Comb c1 = new Comb();
        c1.mul(10,2);
        c1.add(20, 30);
        c1.com(2,4);


        Division d1 =new Division();
        d1.div(30,20);
        d1.mul(2,6);
        d1.add(40,2);

        Multiply mm1 = new Multiply();
        mm1.add(80,60);
        mm1.mul(2,8);

        Maths m1 =new Maths();
        m1.add(20,400);
    }
}