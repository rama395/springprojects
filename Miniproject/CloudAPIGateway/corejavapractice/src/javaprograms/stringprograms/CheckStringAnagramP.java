package javaprograms.stringprograms;


import java.util.Arrays;

// Check if two strings are anagrams
// Two strings are anagrams if they contain the same characters in a different order
//public class CheckStringAnagramP {
//    public static void main(String[] args) {
//        String s1 = "listen";
//        String s2 = "silent";
//        isAnagramEquals(s1, s2);
//        isAnagram(s1, s2);
//
//    }
//
//    //using equals()
//    private static void isAnagramEquals(String s1, String s2) {
//        s1 = s1.replaceAll("\\s", "");
//        s2 = s2.replaceAll("\\s", "");
//        if (s1.length() != s2.length()) {
//            System.out.println("Given strings are not anagrams");
//        } else {
//            char[] c1 = s1.toCharArray();
//            char[] c2 = s2.toCharArray();
//            Arrays.sort(c1);
//            Arrays.sort(c2);
//            if (Arrays.equals(c1, c2)) {
//                System.out.println("Anagrams");
//            } else {
//                System.out.println("not anagrams");
//            }
//        }
//    }
//
//    private static void isAnagram(String s1, String s2) {
//        s1 = s1.replaceAll("\\s", "");
//        s2 = s2.replaceAll("\\s", "");
//        if (s1.length() != s2.length()) {
//            System.out.println("Given strings are not anagrams");
//        }
//        else{
//                char[] c1 = s1.toCharArray();
//                char[] c2 = s2.toCharArray();
//                Arrays.sort(c1);
//                Arrays.sort(c2);
//                for (int i = 0; i < c1.length; i++) {
//                    if (c1[i] == c2[i]) {
//                        System.out.println("Anagrams");
//                        break;
//                    }
//                    else {
//                        System.out.println("not anagrams");
//                        break;
//                    }
//                }
//
//        }
//    }
//}


public class CheckStringAnagramP {
    public static void main(String[] args) {
        String s1 = "silent";
        String s2 = "listen";
        checkStringAnagramIsEquals(s1, s2);
        checkStringAnagram(s1, s2);

    }

    private static void checkStringAnagramIsEquals(String s1, String s2) {
        s1 = s1.replaceAll("\\s", "");
        s2 = s2.replaceAll("\\s", "");
        if (s1.length() != s2.length()) {
            System.out.println("given 2 strings are not anagrams");
        } else {
            char[] ch1 = s1.toCharArray();
            char[] ch2 = s2.toCharArray();
            Arrays.sort(ch1);
            Arrays.sort(ch2);
            if (Arrays.equals(ch1, ch2)) {
                System.out.println("Given 2 strings are anagrams");
            } else {
                System.out.println("Given 2 strings are not anagrams");
            }
        }
    }

    private static void checkStringAnagram(String s1, String s2) {
        s1 = s1.replaceAll("\\s", "");
        s2 = s2.replaceAll("\\s", "");
        if (s1.length() != s2.length()) {
            System.out.println("given 2 strings are not anagrams");
        } else {
            char[] ch1 = s1.toCharArray();
            char[] ch2 = s2.toCharArray();
            Arrays.sort(ch1);
            Arrays.sort(ch2);
            for (int i = 0; i < ch1.length; i++) {
                if (ch1[i] == ch2[i]) {
                    System.out.println("Given 2 strings are anagrams");
                    break;
                } else {
                    System.out.println("Given 2 strings are not anagrams");
                    break;
                }
            }
        }

    }
}


