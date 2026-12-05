import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

public class HashTableTests {

    private HashTable<Integer, Integer> getTable(int len) {
        HashTable<Integer, Integer> tb = HashTable.emptyTable();
        new Random().ints(len, 1, 11).forEach(e -> tb.setItem(e, e * 10));
        return tb;
    }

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


    @Test
    void testSize() {
        var tb = getTable(10);
        assertEquals(10, tb.size());
    }

    @Test
    void testGet() {
        var tb = getTable(10);
        tb.setItem(100, 1);
        assertEquals(1, tb.getItem(100));
    }

    @Test
    void testEmpty() {
        assertEquals(0, HashTable.emptyTable().size());
        assertFalse(HashTable.emptyTable().contains("hello"));
    }

    @Test
    void testSet() {
        var tb = getTable(3);
        tb.setItem(10, 0);
        tb.setItem(1000, 1900);
        assertEquals(1900, tb.getItem(1000));
    }

    @Test
    void testEntries() {
        HashTable<Integer, Integer> tb = HashTable.emptyTable();
        tb.setItem(0, 1);
        tb.setItem(1, 10);
        tb.setItem(2, 20);
        assertEquals(new HashNode<>(0, 1, new HashNode<>(1, 10, new HashNode<>(2, 20))), tb.entries());
    }

    @Test
    void testHashNode() {
        assertEquals("HashNode[key=1, value=1, rest=null]", new HashNode<>(1, 1).toString());
    }

    @Test
    void testConcatNodes() {
        var a = new HashNode<>(1, 1, new HashNode<>(10, 10));
        var b = new HashNode<>(20, 20, new HashNode<>(30, 30));
        assertEquals("HashNode[key=1, value=1, rest=HashNode[key=10, value=10, rest=HashNode[key=20, value=20, rest=HashNode[key=30, value=30, rest=null]]]]", HashNode.concat(a, b).toString());
    }

    @Test
    void testRemoveChain() {
        var a = new HashNode<>(1, 1, new HashNode<>(10, 10, new HashNode<>(20, 20, new HashNode<>(30, 30))));
        assertEquals("HashNode[key=1, value=1, rest=HashNode[key=20, value=20, rest=HashNode[key=30, value=30, rest=null]]]", HashNode.removeFromChain(a, new HashNode<>(10, 10)).toString());
    }
}
