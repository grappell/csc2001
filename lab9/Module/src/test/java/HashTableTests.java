import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.CompositeProcessor;

import java.io.IOException;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

public class HashTableTests {
    @Test
    void testGeneral() {

        HashTable<String, Integer> tb = HashTable.emptyTable();
        for (int i = 0; i < 10; i++) {
            tb.setItem(Character.toString((char) (65 + i)), 10 * i);
        }

        System.out.println(tb.entries());
        tb.removeItem("G");

        System.out.println(tb.entries());
        System.out.println(tb.contains("G"));

        System.out.println(tb.getItem("C"));
        System.out.println(tb.contains("C"));

    }
}
