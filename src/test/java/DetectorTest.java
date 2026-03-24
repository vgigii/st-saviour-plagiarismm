package test.java;

import main.java.Detector;

public class DetectorTest {


   public static void main(String[] args) {

       System.out.println("------- Running Detector Tests -------\n");

       test("hello world", "world", true);
       test("hello world", "java", false);

       test("two roads diverged in a wood",
            "two roads diverged in a wood", true);

       test("two roads diverged in a wood",
            "two streets diverged in a wood", false);

       test("HELLO WORLD".toLowerCase(), "hello world", true);

       test("and both that morning equally lay",
            "that morning equally lay", true);

       System.out.println("\n------- Tests Finished -------");
   }

   public static void test(String text, String pattern, boolean expected) {
       boolean result = Detector.rabinKarpSearch(text, pattern);

       if (result == expected) {
           System.out.println("PASS ✅ | Pattern: \"" + pattern + "\"");
       } else {
           System.out.println("FAIL ❌ | Pattern: \"" + pattern + "\"");
       }
   }
}

