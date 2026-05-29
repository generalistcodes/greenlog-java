package io.greenlog.java;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class StreamsTest {

    @Test
    void testFilterEven() {
        List<Integer> result = Streams.filterEven(List.of(1,2,3,4,5,6));
        assertEquals(List.of(2,4,6), result);
    }

    @Test
    void testSumSquares() {
        assertEquals(14, Streams.sumSquares(List.of(1,2,3)));
    }
}
