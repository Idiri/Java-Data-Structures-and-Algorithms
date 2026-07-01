package HashTable;

import java.util.Hashtable;

public class Main {
    public static void main(String[] args) {

        // Hashtable = a data structure that stores unique keys to values ex. <Integer, String>
        //             Each key/value pair is known as an Entry
        //             Not ideal for small data sets, great with large data sets
        // hashing = takes a key and computes an integer (formula will vary based on key & data type)
        //           in a hashtable, we use the hash % capacity to calculate an index number
        //           key.hashCode() % capacity = index
        // bucket = an indexed storage location for one or more Entries
        //          can store multiple entries in case of a collision similarly to linkedlist
        // collision = hash function generates the same index for more than one key
        //             less collections = more efficiency
        // Runtime complexity: Best case O(1)
        //                     worst case O(n)
        Hashtable<String, String> table = new Hashtable<>();

        table.put("100", "Spongebob");
        table.put("123", "Patrick");
        table.put("321", "Sandy");
        table.put("355", "Squidward");
        table.put("777", "Gary");

        for(String key : table.keySet()){
            System.out.println(key.hashCode() % 11 + "\t" + key + "\t" + table.get(key));
        }




    }
}
