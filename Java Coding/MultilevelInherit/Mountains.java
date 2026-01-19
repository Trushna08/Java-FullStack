package MultilevelInherit;

class Mount {
    void Climb(){
        System.out.println("Mountains Climber");
    }
}

class Hills extends Mount{
    void Height(){
        System.out.println("Hills Height is Big");
    }
}

class Peak extends Hills{
    void Top(){
        System.out.println("Peak are at Top Level");
    }
}

public class Mountains{
    static void main(String[] args) {
        Peak P = new Peak();
        P.Climb();
        P.Height();
        P.Top();

    }
}
