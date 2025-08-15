package com.codingtest.stringmanipulation;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StringProcessorTest {

    @Test
    public void testRemoval() {
        // Test case 1: aabcccbbad
        List<String> result = StringProcessor.processRemoval("aabcccbbad");
        assertEquals(3, result.size());
        assertEquals("aabbbad", result.get(0));
        assertEquals("aaad", result.get(1));
        assertEquals("d", result.get(2));

        // Test case 2: aaabbb
        result = StringProcessor.processRemoval("aaabbb");
        assertEquals(2, result.size());
        assertEquals("bbb", result.get(0));
        assertEquals("", result.get(1));

        // Test case 3: a
        result = StringProcessor.processRemoval("a");
        assertEquals(0, result.size());

        // Test case 4: empty
        result = StringProcessor.processRemoval("");
        assertEquals(0, result.size());

        // Test case 5: aaa
        result = StringProcessor.processRemoval("aaa");
        assertEquals(1, result.size());
        assertEquals("", result.get(0));

        // Test case 6: no removal needed
        result = StringProcessor.processRemoval("abc");
        assertEquals(0, result.size());
    }

    @Test
    public void testReplacement() {
        // Test case 1: abcccbad
        List<String> result = StringProcessor.processReplacement("abcccbad");
        assertEquals(3, result.size());
        assertEquals("abbbad, ccc is replaced by b", result.get(0));
        assertEquals("aaad, bbb is replaced by a", result.get(1));
        assertEquals("d", result.get(2));

        // Test case 2: ccc
        result = StringProcessor.processReplacement("ccc");
        assertEquals(1, result.size());
        assertEquals("b, ccc is replaced by b", result.get(0));

        // Test case 3: bbb
        result = StringProcessor.processReplacement("bbb");
        assertEquals(1, result.size());
        assertEquals("a, bbb is replaced by a", result.get(0));

        // Test case 4: aaa
        result = StringProcessor.processReplacement("aaa");
        assertEquals(1, result.size());
        assertEquals("", result.get(0));

        // Test case 5: cccc
        result = StringProcessor.processReplacement("cccc");
        assertEquals(1, result.size());
        assertEquals("b, cccc is replaced by b", result.get(0));

        // Test case 6: bbba
        result = StringProcessor.processReplacement("bbba");
        assertEquals(1, result.size());
        assertEquals("aa, bbb is replaced by a", result.get(0));

        // Test case 7: no change
        result = StringProcessor.processReplacement("abc");
        assertEquals(0, result.size());
    }
}