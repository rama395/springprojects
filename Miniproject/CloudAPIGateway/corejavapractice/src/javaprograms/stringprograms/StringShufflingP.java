
package javaprograms.stringprograms;

//given string is shuffle of 2 strings or not
//public class StringShufflingP
//{
//    public static void main(String[] args) {
//        String s1="abc";
//        String s2="def";
//        String s3="adbecf";
//        stringIsValidShuffle(s1,s2,s3);
//
//    }
//    private static void stringIsValidShuffle(String s1,String s2,String s3)
//    {
//     int first=0;
//     int second=0;
//     for (int i=0;i<s3.length();i++)
//     {
//         char ch=s3.charAt(i);
//         if (first<s1.length() && s1.charAt(first)==ch)
//         {
//             first++;
//         } else if (second<s2.length() && s2.charAt(second)==ch) {
//             second++;
//         }
//         else{
//             System.out.println("3rd string is not shuffle of 2 strings");
//             return;
//         }
//     }
//        System.out.println("3rd string is valid shuffle of 2 strings");
//    }
//
//}
public class StringShufflingP {
    public static void main(String[] args) {
        String str1 = "abc";
        String str2 = "def";
        String str3 = "adebcf";
        stringShuffle(str1, str2, str3);
    }

    private static void stringShuffle(String s1, String s2, String s3) {
        int first = 0;
        int second = 0;
        for (int i = 0; i < s3.length(); i++) {
            char ch = s3.charAt(i);
            if (first < s1.length() && s1.charAt(first) == ch) {
                first++;
            } else if (second < s2.length() && s2.charAt(second) == ch) {
                second++;
            } else {
                System.out.println("String is not shuffle of given two strings");
                return;
            }
        }
        System.out.println("Given string is valid shuffle of 2 Strings");
    }
}
