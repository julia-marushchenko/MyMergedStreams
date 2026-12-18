/**
 *  Java program to merge two streams.
 */

package com.mycollections;

import java.util.stream.Stream;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating two streams.
        Stream<Integer> numbers = Stream.of(1, 5, 3, 2, 7);

        Stream<Integer> numbers1 = Stream.of(4, 6, 0, 8);

        // Merged streams.
        Stream<Integer> mergedNumbers = Stream.concat(numbers, numbers1);

        // Display.
        System.out.println("Stream of numbers:");
        mergedNumbers.sorted().forEach(System.out::println);

    }
}