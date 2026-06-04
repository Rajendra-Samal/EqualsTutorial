package EqualsTutorial.com;

public class StringComparison {
    public static void main(String[] args) {

        String s = "rajendra";
        String s1 = "rajendra";
        String s2 = "samal";
        String s3 = "kumar";
        String s4 = new String("rajendra");
        String s5 = new String("samal");
        String s6 = new String("kumar");

        System.out.println(s == s1); //true
        System.out.println(s==s2); //false
        System.out.println(s==s3); //false
        System.out.println(s ==s4); //false
        System.out.println(s==s5); //false

        System.out.println(s.equals(s1)); //true
        System.out.println(s1.equals(s3)); //false
        System.out.println(s2.equals(s4)); //false
    }
}
