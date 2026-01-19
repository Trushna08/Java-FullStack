package SingleInherit;

public class Alpha {
    void A(){
        System.out.println("A Alpha");
    }
}

class Beta extends Alpha{
    void B(){
        System.out.println("B Aplha");
    }
}

class Result{
    static void main(String[] args) {
        Beta obj = new Beta();
        obj.A();
        obj.B();
    }

}
