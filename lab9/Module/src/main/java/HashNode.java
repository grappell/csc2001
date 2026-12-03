// Name: Grayson A.
/** TODO: Complete data definition of the record
 *
*/

public record HashNode<K, V>(K key, V value, HashNode<K, V> rest) {

    /**
     * Create a HashNode with no other items
     * @param key the key
     * @param value the value
     */
    public HashNode(K key, V value) {
        this(key, value, null);
    }

    /**
     * Concatenate two linked lists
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
     * @param chain the list
     * @param matcher the node to remove
     * @return the new chain, without the matched element
     */
    public static <K, V> HashNode<K, V> removeFromChain(HashNode<K, V> chain, HashNode<K, V> matcher) {
        HashNode<K, V> active = chain;
        HashNode<K, V> previous = null;
        while(active.rest() != null) {
            if(active.equals(matcher)) break;
            previous = active;
            active = active.rest();
        }
        return (active.rest() != null && active.rest().equals(matcher)) ? concat(previous, active.rest()) : null;
    }
}
