public class WSUStudent {
    private String name;
    private int age;
    private String uid;
    private double gpa;

    public WSUStudent() {
        name = "No name given";
        age = 0;
        uid = "Undefined UID";
        gpa = 0;
    }

    public WSUStudent(String newName, int newAge, String newUid, double newGpa) {
        name = newName;
        age = newAge;
        uid = newUid;
        gpa = newGpa;
    }

    public void print() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("UID: " + uid);
        System.out.println("GPA: " + gpa);
    }
}

class Masters extends WSUStudent {
    void major() {

    }
}


class Phd extends WSUStudent {
    void theses() {

    }

    void grant() {
        
    }
}
