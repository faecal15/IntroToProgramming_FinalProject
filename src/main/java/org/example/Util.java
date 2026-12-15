package org.example;

public class Util {
    /**
     * Converts a String to Title Case
     * @param str the entered string
     * @return the string in Title Case
     */
    public static String toTitleCase(String str) {
        String[] words = str.split(" ");
        StringBuilder inTitle = new StringBuilder();

        for (String word : words) {
            inTitle.append(word.substring(0, 1).toUpperCase() + word.toLowerCase() + " ");
        }

        return inTitle.toString();
    }
}
