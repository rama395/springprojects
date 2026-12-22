package javaprograms.langpackage;

public class OverRidingEqualsAndHashcode
{
    public static void main(String[] args) {
        Students s1=new Students("rosy",300);
        Students s2=new Students("rosy",300);
        Students s3=new Students("Jack",150);
        System.out.println(s1==s2);
        System.out.println(s1.equals(s2));
        System.out.println(s1==s3);
        System.out.println(s1.equals(s3));

    }
}
