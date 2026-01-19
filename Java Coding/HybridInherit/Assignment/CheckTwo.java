package Assignment;

public class CheckTwo {
    static void main(String[] args) {
        int[] A1 ={22,33,4,5,65,88,77};
        boolean found65= false;
        boolean found77= false;

        for(int i=0;i< A1.length;i++)
        {
            if (A1[i]==65) found65 = true;
            if (A1[i]==77) found77 = true;
        }//different logic of checking element.

        System.out.println(found65 & found77);
    }
}
