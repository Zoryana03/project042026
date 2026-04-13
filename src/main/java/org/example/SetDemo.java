package org.example;

import java.util.*;

public class SetDemo {
    public void showSets() {
        List<Integer> numbers = Arrays.asList(5, 3, 8, 1, 5, 3, 9);

        Set<Integer> hashSet = new HashSet<>(numbers);
        Set<Integer> linkedHashSet = new LinkedHashSet<>(numbers);
        Set<Integer> treeSet = new TreeSet<>(numbers);

        System.out.println("HashSet:");
        System.out.println(hashSet);

        System.out.println("LinkedHashSet:");
        System.out.println(linkedHashSet);

        System.out.println("TreeSet:");
        System.out.println(treeSet);
    }
}
