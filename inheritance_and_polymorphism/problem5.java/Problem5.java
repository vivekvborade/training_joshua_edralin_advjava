package inheritance_and_polymorphism.problem5.java;

public class Problem5 {
    public final void method() {
        System.out.println("Here is the method");
    }
}

class AttemptOverride extends Problem5 {
    public final void method() {
        System.out.println("Here is the new method");
    }

    public static void main(String[] args) {
        AttemptOverride a = new AttemptOverride();
        a.method;
    }
}

// method() in AttemptOverride cannot orerride method() in Problem5, overriden method is final