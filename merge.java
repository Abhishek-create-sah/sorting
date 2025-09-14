public class merge {

  //This method is used to sort an array using the merge sort algorithm
  public static void mergesort(int arr[] , int s , int e) {
    //If the start index is greater than or equal to the end index, return
    if (s >= e) {
      return;
    }

    //Calculate the middle index of the array
    int mid = s + (s-e)/2 ;
    //Recursively call the mergesort method on the left half of the array
    mergesort(arr, s, mid);
    //Recursively call the mergesort method on the right half of the array
    mergesort(arr, mid+1, e);

    //Call the merg method to merge the two halves of the array
    merg(arr,s,mid,e) ;




  }
      //This method merges two sorted subarrays into a single sorted array
      public static void merg(int arr[], int s , int mid , int e) {
      //Create a temporary array to store the merged array
      int temp[] = new int[e-s+1] ;
      //Initialize the starting index of the first subarray
      int i = s;
      int j = mid + 1,k = 0 ;
      

      while (s <= mid || j <= e) {
        //If the element in the first subarray is smaller or equal to the element in the second subarray
        if (arr[i] <= arr[j]) {
          //Store the element in the temporary array
          temp[k] = arr[i];
          //Move to the next element in the first subarray
          i++ ;
        }
        else {
          //Store the element in the temporary array
          temp[k] = arr[j];
          //Move to the next element in the second subarray
          j++ ;
        } k++ ;
      }

      while (s <= mid) {
        //Store the remaining elements in the first subarray in the temporary array
        arr[k++] = arr[i++] ;
      }

      while (j <= e) {
        //Store the remaining elements in the second subarray in the temporary array
        arr[k++] = arr[j++];
        
      }

      //Copy the elements from the temporary array to the original array
      for ( k= 0, i = s; k < temp.length; k++ , i++) {
        arr[i] = temp[k];
      }


    }
    public static void printarr(int arr[] ) {
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }
  }

  public static void main(String[] args) {
    int arr[] = {5,4,1,2,3};
    mergesort(arr,0,arr.length - 1);
    printarr(arr);
  }
}
