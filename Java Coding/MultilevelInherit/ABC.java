package MultilevelInherit;

 class A{
     void MethodA(){
         System.out.println("A");
     }
}

class B extends A{
     void MethodB(){
         System.out.println("B");
     }
}

class C extends B{
     void MethodC(){
         System.out.println("C");
     }
}

public class ABC{

   public static void main(String[] args) {
        C obj =new C();
        obj.MethodA();
        obj.MethodB();
        obj.MethodC();
    }
}
