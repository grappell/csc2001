/**
 * Name: Grayson A.
 * Data definition: k --> key, v --> value created to the key
 * Purpose: Hold key-value pair data in a map, enabling closer to o(1) search and insert time
*/
public class HashTable<K, V> implements MyMap<K, V> {

  private static final int DEFAULT_TABLE_SIZE = 2;
  private static final double LOAD_FACTOR_LIMIT = 1.0;
  private HashNode<K, V>[] table;
  private int size;

  /**
   * Instantiates a new Hash table.
   *
   * Example: new HashTable(organizedTable, activeElements) -> HashTable
   *
   * @param table the table, preorganized
   * @param size  the active elements
   */
  public HashTable(HashNode<K, V>[] table, int size) {
    this.table = table;
    this.size = size;
  }

  /**
   * Instantiates a new empty Hash table.
   *
   * Example: new HashTable() -> empty table
   */
  private HashTable() {
    this.table = buildArray(DEFAULT_TABLE_SIZE);
    this.size = 0;
  }

  /**
   * Empty table hash table.
   *
   * Example: HashTable.emptyTable() -> new HashTable<K, V>
   *
   * @param <K> the type parameter
   * @param <V> the type parameter
   * @return the hash table
   */
  public static <K, V> HashTable<K, V> emptyTable() {
    return new HashTable<>();
  }

  /**
   * Create an array of <K, V> type
   *
   * Example: buildArray(10) -> HashNode<K, V>[]
   *
   * @param size the length of the array
   * @return the built array
   */
  @SuppressWarnings("unchecked")
  private HashNode<K, V>[] buildArray(int size) {
    return (HashNode<K, V>[]) new HashNode[size];
  }

  /**
   * Get an item from the Map
   *
   * Example: getItem("Meaning of life") -> 42
   *
   * @param key the key of the element
   * @return the value related to the key
   * @throws IllegalArgumentException if the key does not exist
   */
  @Override
  public V getItem(K key) {

    var list = table[key.hashCode() % table.length];
    if(list == null) throwException("Item is not present in table");

    var match = match(list, key);
    if(match == null) throwException("Item is not present in table");
    return match.value();

  }

  /**
   * Set a key value pair
   *
   * Example: setItem("Meaning of life",  42) -> void
   *
   * @param key the key
   * @param value the value
   */
  @Override
  public void setItem(K key, V value) {

    var loadFactor = (size + 1.0) / table.length;
    if(loadFactor > LOAD_FACTOR_LIMIT) {
      var active = entries();
      table = buildArray(table.length * 2);
      do {
          setItem(active.key(), active.value());
          active = active.rest();
          size--;
      } while (active != null);
    }

    var i = key.hashCode() % table.length;
    if(table[i] == null) {
      table[i] = new HashNode<>(key, value);
    } else {
      if(match(table[i], key) == null) table[i] = new HashNode<>(key, value, table[i]);
    }

    size++;

  }

  /**
   * Removes a key value pair, returning the removed value
   *
   * Example: removeItem("The Meaning of Life") -> void
   *
   * @param key the key to remove
   * @return the removed value
   */
  @Override
  public V removeItem(K key) {
    var i = key.hashCode() % table.length;
    var match = match(table[i], key);
    if(match == null) throwException("Given key is not present in table");
    table[i] = HashNode.removeFromChain(table[i], match);
    size--;
    return match.value();
  }

  /**
   * Check if a key already exists
   *
   * Example: contains("The meaning of life") -> true
   *
   * @param key the key to check
   * @return true if the element exists in the table
   */
  @Override
  public boolean contains(K key) {
    return match(table[key.hashCode() % table.length], key) != null;
  }

  /**
   * Get the number of elements in the Map
   *
   * Example: size() -> 10
   *
   * @return the number of elements in the Map
   */
  @Override
  public int size() {
    return size;
  }

  /**
   * Get a Linked List of all the items in the Map
   *
   * Example: entries() ->  HashNode<K, V> || null (depending on if the map has elements)
   *
   * @return a Linked List of all the items in the Map
   */
  @Override
  public HashNode<K, V> entries() {
    HashNode<K, V> all = null;
    for (HashNode<K, V> kvHashNode : table) {
        if (kvHashNode != null) all = HashNode.concat(all, kvHashNode);
    }
    return all;
  }

  /**
   * Throw an IllegalArgumentException
   *
   * Example: throwException("BAD BAD BAD!")
   *
   * @param msg specify a message
   */
  private void throwException(String msg) {
    throw new IllegalArgumentException(msg);
  }

  /**
   * Checks if a linked list matches a specific key
   * Example: match(linkedList, 42)
   * @param li the linked list
   * @param key the key to match
   * @return the matching node
   */
  private HashNode<K, V> match(HashNode<K, V> li, K key) {
    var active = li;
    while(active != null) {
      if(active.key().equals(key)) return active;
      if(active.rest() == null) return null;
      active = active.rest();
    }
    return null;
  }
}
