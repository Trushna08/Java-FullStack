package AccessModifierP2;

import AccessModifierP1.Protected;

public class ProtectedSubclass extends Protected {
    static void main(String[] args) {
     ProtectedSubclass obj1 = new ProtectedSubclass();
        System.out.println(obj1.b);
    }
}
