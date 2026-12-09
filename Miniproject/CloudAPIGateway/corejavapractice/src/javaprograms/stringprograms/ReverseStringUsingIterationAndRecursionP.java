package javaprograms.stringprograms;

//public class ReverseStringUsingIterationAndRecursionP {
//    public static void main(String[] args) {
//        String str = "goodmorning";
//        String reversedStr = reverseStringUsingIteration(str);
//        System.out.println("Reversed string using iteration is :" + reversedStr);
//        String reversedStrUsingRecursion = reverseStringUsingRecursion(str);
//        System.out.println("Reversed string using recursion is :" + reversedStrUsingRecursion);
//    }
//
//    private static String reverseStringUsingIteration(String str) {
//        if (str==null) {
//            return str;
//        }
//        StringBuilder stringBuilder=new StringBuilder();
//        for (int i=str.length()-1;i>=0;i--)
//        {
//            stringBuilder.append(str.charAt(i));
//        }
//        return stringBuilder.toString();
//    }
/// /str="goodmorning"
//    //reverseStringUsingRecursion("oodmorning")+g
//    //reverseStringUsingRecursion("odmorning")+o
////reverseStringUsingRecursion("dmorning")+o
//    //reverseStringUsingRecursion("morning")+d
//    //reverseStringUsingRecursion("orning")+m
//    //reverseStringUsingRecursion("rning")+o
////reverseStringUsingRecursion("ning")+r
//    //reverseStringUsingRecursion("ing")+n

////reverseStringUsingRecursion("ng")+i
//    //reverseStringUsingRecursion("g")+n      return "gn"
//
//    //return "g"
//
//
//    private static String reverseStringUsingRecursion(String str) {
//        if (str==null || str.length()<=1)
//        {
//            return str;
//        }
//        return reverseStringUsingRecursion(str.substring(1))+str.charAt(0);
//
//    }
//
//
//}
public class ReverseStringUsingIterationAndRecursionP {
    public static void main(String[] args) {
        String str = "goodmorning";
        String reversedString=reverseStringUsingIteration(str);
        System.out.println("Reversed string: "+reversedString);
        String reversedString1=reverseStringUsingRecursion(str);
        System.out.println("Reversed string: "+reversedString1);

    }

    private static String reverseStringUsingIteration(String s) {
        if (s == null) {
            return s;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i =s.length()-1;i>=0; i--) {
            stringBuilder.append(s.charAt(i));
        }
        return stringBuilder.toString();
    }

    private static String reverseStringUsingRecursion(String s) {
        if (s == null || s.length() <= 1) {
            return s;
        }
        return reverseStringUsingRecursion(s.substring(1)) + s.charAt(0);
    }
}
