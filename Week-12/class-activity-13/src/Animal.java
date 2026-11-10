class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks");
    }
}

class Cat extends Animal {
    void meow() {
        System.out.println("The cat meows");
    }
}

class BigCat extends Cat {
    void kills() {
        System.out.println("The big cat kills.");
    }   
}

class SmallCat extends Cat {
    void pet() {
        System.out.println("Pet the small cat.");
    }
}