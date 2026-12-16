package classes_and_objects.problem10;

import classes_and_objects.problem10.package2.class2;
// Put two classes in different packages and call one from anotther 

public class Problem10 {
    public static void main(String[] args) {
        class2 c2 = new class2();
        c2.greet();
    }
}
