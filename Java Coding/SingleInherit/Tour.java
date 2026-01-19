package SingleInherit;

    class Travel{
        void visit(){
            System.out.println("Visit Method:Travel the world");
        }
    }

    class Trek extends Travel{
        void walk(){
            System.out.println("Walk Method:Trekking begins with Walk");
        }
    }

    public class Tour{
        public static void main(String[] args){
            Trek t=new Trek();
            t.visit();
            t.walk();
        }
    }



