package main.java;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Detector {

    public static void main(String[] args) {

        System.out.println("------- Giselle's Plagiarism Detector -------\n");


        File originalFile = new File("./resources/poem.txt");
        File plagiarizedFile = new File("./resources/cheat.txt");

        try {
            // Read original file into one big string
            Scanner originalScanner = new Scanner(originalFile);
            StringBuilder originalText = new StringBuilder();

            while (originalScanner.hasNextLine()) {
                originalText.append(originalScanner.nextLine().toLowerCase()).append("\n");
            }
            originalScanner.close();

            // Read plagiarized file line by line
            Scanner plagiarizedScanner = new Scanner(plagiarizedFile);
            int lineNumber = 1;

            while (plagiarizedScanner.hasNextLine()) {
                String pattern = plagiarizedScanner.nextLine().toLowerCase().trim();

                // Skip empty lines
                if (pattern.isEmpty()) {
                    lineNumber++;
                    continue;
                }

                if (rabinKarpSearch(originalText.toString(), pattern)) {
                    System.out.println("Plagiarism detected at line " + lineNumber + ":");
                    System.out.println(pattern);
                    System.out.println();
                }

                lineNumber++;
            }

            plagiarizedScanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }

    // Rabin-Karp Algorithm
    public static boolean rabinKarpSearch(String text, String pattern) {
        int d = 256;
        int q = 101;

        int m = pattern.length();
        int n = text.length();

        if (m > n) return false;

        int p = 0;
        int t = 0;
        int h = 1;

        for (int i = 0; i < m - 1; i++)
            h = (h * d) % q;

        for (int i = 0; i < m; i++) {
            p = (d * p + pattern.charAt(i)) % q;
            t = (d * t + text.charAt(i)) % q;
        }

        for (int i = 0; i <= n - m; i++) {

            if (p == t) {
                boolean match = true;
                for (int j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j)) {
                        match = false;
                        break;
                    }
                }
                if (match) return true;
            }

            if (i < n - m) {
                t = (d * (t - text.charAt(i) * h) + text.charAt(i + m)) % q;
                if (t < 0) t += q;
            }
        }

        return false;
    }
}
