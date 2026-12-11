package javaprograms.stringprograms;

import java.util.regex.Pattern;

//public class StringIsDigitP
//{
//    public static void main(String[] args) {
//        String str="r2ama";
//       Pattern pattern=Pattern.compile(".*[0-9].*");
//       if (pattern.matcher(str).matches())
//       {
//           System.out.println("Given string contain digits");
//       }
//       else{
//           System.out.println("does not contain digits");
//       }
//
//    }
//}
public class StringIsDigitP {
    public static void main(String[] args) {
        String s = "helloworld1";
        stringContainsDigit(s);
    }

    private static void stringContainsDigit(String s) {
        Pattern pattern = Pattern.compile(".*[0-9].*");
        if (pattern.matcher(s).matches()) {
            System.out.println("String contains digits");
        } else {
            System.out.println("String does not contain digits");
        }
    }
}
