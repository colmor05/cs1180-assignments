public class Class13 {
    public static void main(String[] args) throws Exception {
        Dog myDog = new Dog();
        Cat myCat = new Cat();
        BigCat big = new BigCat();
        SmallCat small = new SmallCat();

        myDog.eat();
        myDog.bark();
        myCat.eat();
        myCat.meow();

        big.meow();
        big.kills();
        small.meow();
        small.pet();
    }
}
