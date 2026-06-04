package EqualsTutorial.com;

import java.util.Objects;

class Student2 {
    int id;
    String name;

    public Student2(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student2 student = (Student2) o;
        return id == student.id && Objects.equals(name, student.name);
    }

}

public class CustomEqualCompare {
    public static void main(String[] args) {
        Student2 s1 = new Student2(101, "Rajendra");
        Student2 s2 = new Student2(101, "Rajendra");
        Student2 s3 = s1;

        System.out.println(s1 == s2); // false, different objects
        System.out.println(s1.equals(s2)); // true, same content
        System.out.println(s1 == s3); // true, same reference
    }
}
