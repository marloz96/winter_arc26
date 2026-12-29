public class Array{

    // In: an array
    // Out: the biggest number in an array
    // Assume: an array with at least one number in it

    static int biggest(int[] arr){
        int best = arr[0];
        for (int i = 1; i < arr.length; i++){
            if (best < arr[i]){
                best = arr[i];
            }
        }
        return best;
    }

    // In: an array
    // Out: the array but in reverse
    // Assume: an array with at least one number in it

    static void reverse(int[] car) {
        for (int i = 0; i < car.length/2; i++){
            int right = car.length - 1 - i;
            int temp = car[i];
            car[i] = car[right];
            car[right] = temp;
            
        }
    }

    // In: an array and a target number n
    // Out: the first index in which n is found, if not found -1 is returned
    // Assumes: array != null

    static int linearSearch(int[] array, int n){
        for (int i = 0; i < array.length; i++){
            if (n == array[i]) {
                return i;
            }
        }
        return -1;
    }

    // In: an array in ascending order and a target number n
    // Out: the index in which n is found, if not found -1 is returned
    // Assumes: the array is sorted in ascending order

    static int binarySearch(int[] array, int n) {
        int low = 0;                                       // first car
        int high = array.length - 1;                           // last car
        while (low <= high) {                              // at least one car between the fences
            int middle = (low+high)/2;                     // halfway between low and high
            if (array[middle] < n) {
                low = middle + 1;                          // just past middle
            } else if (array[middle] > n) {
                high = middle - 1;                         // just before middle
            } else {
                return middle;
        }
    }
        return -1;                                         // fences crossed: not found
}


    public static void main(String[] args){
        //arrays of random numbers
        int[] train = {5,88,9,100,512,4,3212,1221,-2,314159,23}; 
        int[] cargo = {2,5,8,12,16,23,38,56,72,91}; // used for binary search, will redo later day with unordered array, ordering before hand

        //-----------------------------------------------------//

        System.out.println(biggest(train)); //outputs biggest of the numbers in array
        System.out.println(java.util.Arrays.toString(train)); //prints to terminal entire array
        reverse(train);
        System.out.println(java.util.Arrays.toString(train)); // prints to terminal entire array after reverse method


        // practice of swapping 1st and last index
        int[] tube = {1, 2, 3, 4, 5};
        int[] temp = {0};
        temp[0] = tube[0];
        tube[0] = tube[tube.length - 1];
        tube[tube.length - 1] = temp[0];
        System.out.println(tube[0] + " " + tube[4]);   // should print 5 1

        reverse(train); // reverse train again for testing sake

        // practice with linearSearch and binarySearch methods
        System.out.println(linearSearch(train, 52));
        System.out.println(linearSearch(train, 1221));
        System.out.println(binarySearch(cargo, 91));

    }




}
