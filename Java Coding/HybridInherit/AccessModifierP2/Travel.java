package AccessModifierP2;

import AccessModifierP1.Tourist;

public class Travel extends Tourist{

        public void display() {
            System.out.println(a);  //public are accessible everywhere
            System.out.println(name);  //protected accessed through public & protected only
          //  System.out.println(z);    //default
          //  System.out.println(place);   //private
        }

    static void main(String[] args) {
        Travel t = new Travel();
        t.display();

    }

    }

