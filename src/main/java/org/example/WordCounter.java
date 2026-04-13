package org.example;

import java.util.HashMap;
import java.util.Map;

public class WordCounter {
    public Map<String, Integer> countWords(String text) {
        Map<String, Integer> map = new HashMap<>();

        text = text.toLowerCase();

        text = text.replaceAll("[^a-zа-яіїєґ\\s]", "");

        String[] words = text.split("\\s+");

        for (String word : words) {
            if (word.isEmpty()) continue;

            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        return map;
    }

    public void printMap(Map<String, Integer> map) {
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
