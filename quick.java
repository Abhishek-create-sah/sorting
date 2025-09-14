public class quick {
  public static void quicksort(int arr[], int s , int e) {
    if (s >= e) {
      return ;
    }
    int pivted = partition(arr, s, e) ;
    quicksort(arr, s, pivted - 1);
    quicksort(arr, pivted + 1, e);

  }

  public static int partition(int arr[], int s , int e) {
    // set the pivot to the last element of the array
    int pivot = arr[e] ;
    // set i to the index before the start of the array
    int i = s - 1 ; // make place for elemts less than pivot
    // loop through the array
    for (int j = s; j < e; j++) {
      
      // if the current element is less than or equal to the pivot
      if (arr[j] <= pivot) {
        // increment i
        i++ ;
        // swap the current element with the element at index i
        int temp = arr[j] ;
        arr[j] = arr[i] ;
        arr[i] = temp ;
      }
    }
      // swap the pivot with the element at index i
      i++;
      int temp = pivot ;
      arr[e]  = arr[i] ;
      arr[i] = temp;
      // return the index of the pivot
      return i ;
      
    }
    //This method prints out an array of integers
    public static void printarr(int arr[] ) {
    //Loop through the array
    for (int i = 0; i < arr.length; i++) {
      //Print out each element in the array
      System.out.print(arr[i] + " ");
    }
  }

  public static void main(String[] args) {
    // Declare an array of integers
    int arr[] = {5,4,1,-2,2,3};
    // Call the quicksort method on the array
    quicksort(arr,0,arr.length - 1);
    // Print the sorted array
    printarr(arr);
  }    
}
