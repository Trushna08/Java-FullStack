package MultilevelInherit;

public class HillStation {
    void Manali(){
        System.out.println("Manali");
    }
}

class Shimla extends HillStation{
    void Air(){
        System.out.println("Air");
    }
}

class Kashmir extends Shimla{
    void Snow(){
        System.out.println("Snow");
    }
}

class Main{
    static void main(String[] args) {
        Kashmir k = new Kashmir();
        k.Manali();
        k.Snow();
        k.Air();
    }
}