package wrappers_and_nested_classes.problem5;

// Declare variables with var for an int, a string and a list, and print their types.

import java.util.ArrayList;

public class problem5 {
    public static void main(String[] args) {
        var i = 23;
        var s = "string";
        var l = new ArrayList<String>();
        System.out.println("i is a: " + ((Object) i).getClass().getSimpleName());
        System.out.println("s is a: " + (s.getClass().getSimpleName()));
        System.out.println("l is a: " + (l.getClass().getSimpleName()));
    }

}
