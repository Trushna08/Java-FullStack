package MultilevelInherit;

public class Country {
    void Count(){
        System.out.println("Country names");
    }
}

class States extends Country{
    void Capital(){
        System.out.println("Capital");
    }
}

class City extends States{
    void Famous(){
        System.out.println("City.Famous");
    }
}

class Main1{
    static void main(String[] args) {
        City c =new City();
        c.Count();
        c.Capital();
        c.Famous();
    }
}
