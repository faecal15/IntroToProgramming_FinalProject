package org.example;

public class Util {
    public static String toTitleCase(String str) {
        String[] words = str.split(" ");
        StringBuilder inTitle = new StringBuilder();

        for (String word : words) {
            inTitle.append(word.substring(0, 1).toUpperCase() + word.toLowerCase() + " ");
        }

        return inTitle.toString();
    }
}
