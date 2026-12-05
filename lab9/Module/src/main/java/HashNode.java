import java.util.Objects;

/**
 * Name: Grayson A.
 * Data definition: K ->  key, V -> value related to the key, rest -> linked list chain
 * Purpose: Act as a node holding a kv pair, and a link to the rest of the linked list
*/

public record HashNode<K, V>(K key, V value, HashNode<K, V> rest) {

    /**
     * Create a HashNode with no other items
     * Example: new HashNode(10, 10) -> HashNode<Integer, Integer>{10, 10, null}
     * @param key the key
     * @param value the value
     */
    public HashNode(K key, V value) {
        this(key, value, null);
    }

    /**
     * Concatenate two linked lists
     * Example: {10, 10, {1, 2, null}}.concat({20, 20, null}) -> {10, 10, {1, 2, {20, 20, null}}}
     * @param first the first list to concatenate
     * @param rest the second list to concatenate
     * @return the combined list
     */
    public static <K, V> HashNode<K, V> concat(HashNode<K, V> first, HashNode<K, V> rest) {
        if(first == null) return rest;
        return new HashNode<>(first.key(), first.value(), concat(first.rest(), rest));
    }

    /**
     * Remove a specific Node from a linked list
     * Example: HashNode.removeFromChain({10, 10, {1, 2, {20, 20, null}}}, {1, 2, null}) -> {10, 10, {20, 20, null}}
     * @param chain the list
     * @param matcher the node to remove
     * @return the new chain, without the matched element
     */
    public static <K, V> HashNode<K, V> removeFromChain(HashNode<K, V> chain, HashNode<K, V> matcher) {

        if (chain == null) return null;
        if (chain.equalsWithoutChain(matcher)) return chain.rest();
        return new HashNode<>(chain.key(), chain.value(), removeFromChain(chain.rest(), matcher));

    }

    private boolean equalsWithoutChain(HashNode<K, V> o) {
        return Objects.equals(key, o.key) && Objects.equals(value, o.value);
    }
}
