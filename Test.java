package EqualsTutorial.com;

public class Test {
    public static void main(String[] args) {
        //primitive (equals cant use primitive)
        int a= 10;
        int b= 10;
        System.out.println(a == b); //true .check content (primitive type)

        // String class(== checks reference and .equals check content)
        String s1 = "hello";
        String s2 = "hello";
        String s3 = new String("hello");
        System.out.println(s1 == s2); // true .(same literal, string pool)
        System.out.println(s1 == s3); // false .(s3 is a new object)
        System.out.println(s1.equals(s2)); //true .(content comparison)
        System.out.println(s2.equals(s3)); //true .(content comparison)

        // Custom class(== checks reference and .equals check reference)
        Test t1 = new Test();
        Test t2 = new Test();
        Test t3 = t1;
        System.out.println(t1 == t2); // false (different object)
        System.out.println(t2 == t3);//  false
        System.out.println(t1.equals(t2)); //false
        System.out.println(t2.equals(t3)); //false
    }
}
