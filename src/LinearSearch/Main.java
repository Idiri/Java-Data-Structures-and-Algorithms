package LinearSearch;

public class Main {
    public static void main(String[] args) {

        // Linear search = iterate through a collection one element at a time
        //                 runtime complexity: O(n)
        //
        //                 Disadvantages:
        //                 Slow for large data sets

        //                 Advantages:
        //                 Fast for searches of small to medium data sets
        //                 Does not need to be sorted
        //                 Useful for data structures that do not have
        //                 random access (Linked List)

        int[] array = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int index = LinearSearch(array, 1);

        if(index != -1){
            System.out.println("Element found at index: " + index);
        }else{
            System.out.println("Element not found");
        }

    }
    private static int LinearSearch(int[] array, int value){
        for(int i = 0; i < array.length; i++){
            if(array[i] == value){
                return i;
            }
        }

        return -1;
    }
}
