package inheritance_and_polymorphism.problem4;

public class Animal {
    public void sound() {
        System.out.println("");
    }

    public static void main(String[] args) {
        Animal[] animalList = {new Dog(), new Cat(), new Lion()};
        for (Animal animal: animalList) {
            animal.sound();
        }
    }
}

class Dog extends Animal {
    public void sound() {
        System.out.println("bark");
    }
}

class Cat extends Animal {
    public void sound() {
        System.out.println("meow");
    }
}

class Lion extends Animal {
    public void sound() {
        System.out.println("roar");
    }
}

