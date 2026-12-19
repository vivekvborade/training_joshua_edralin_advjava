package exception_handling.problem4;

// Create a custom exception InvalidAgeException and throw it when age < 18.
public class Person {
    String name;
    int age;

    public Person (String name, int age) throws InvalidAgeException{
        this.name = name;
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or older");
        }
        this.age = age;
    }
}

class Main {
    public static void main(String[] args) {
        try {
            Person person = new Person("Joe", 17);
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
    }
}
