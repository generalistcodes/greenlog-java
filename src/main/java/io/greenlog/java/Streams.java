package io.greenlog.java;

import java.util.List;
import java.util.stream.Collectors;

public class Streams {

    public static List<Integer> filterEven(List<Integer> numbers) {
        return numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
    }

    public static int sumSquares(List<Integer> numbers) {
        return numbers.stream()
            .mapToInt(n -> n * n)
            .sum();
    }
}
