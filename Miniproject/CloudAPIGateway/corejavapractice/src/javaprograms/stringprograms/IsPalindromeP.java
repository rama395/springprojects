package javaprograms.stringprograms;

//public class IsPalindromeP
//{
//    public static void main(String[] args) {
//        String str="adidas";
//        palindrome(str);
//        palindromeEfficientApproach(str);
//    }
//
//    private static void palindrome(String str)
//    {
//        StringBuilder stringBuilder=new StringBuilder(str);
//        String strRev=stringBuilder.reverse().toString();
//        if (str.equalsIgnoreCase(strRev))
//        {
//            System.out.println("palindrome");
//        }
//        else{
//            System.out.println("not a palindrome");
//        }
//    }
//
//    private static void palindromeEfficientApproach(String str)
//    {
//        int first=0;
//        int last=str.length()-1;
//        while(first<=last)
//        {
//            if (str.charAt(first)!=str.charAt(last))
//            {
//                System.out.println("not a palindrome");
//                return;
//            }
//            first++;
//            last--;
//        }
//        System.out.println("palindrome");
//    }
//}

public class IsPalindromeP {
    public static void main(String[] args) {
        String s = "madam";
        isPalindrome(s);
        isPalindromeEfficientApproach(s);


    }

    private static void isPalindrome(String s) {
        StringBuilder stringBuilder = new StringBuilder(s);
        String strRev = stringBuilder.reverse().toString();
        if (s.equalsIgnoreCase(strRev)) {
            System.out.println("It is palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }

    private static void isPalindromeEfficientApproach(String s) {
        int first = 0;
        int last = s.length() - 1;
        while (first <= last) {
            if (s.charAt(first) != s.charAt(last)) {
                System.out.println("Not a palindrome");
                return;
            }
            first++;
            last--;
        }
        System.out.println("Palindrome");
    }
}