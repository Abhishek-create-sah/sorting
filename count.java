public class count {
  // Used to sort short range of array where frequency is more like marks.....
  public static void countsort(int arr[]) {
    int largst = Integer.MIN_VALUE;
    for (int i = 0; i < arr.length; i++) {
      largst = Math.max(arr[i],largst);
    }

    int count[] = new int[largst+1];
    for (int i = 0; i < arr.length; i++) {
      count[arr[i]]++;
    }

    int j = 0;
    for (int i = 0; i < count.length; i++) {
      while (count[i] > 0) {
        arr[j] = i ;
        j++;
        count[i]--;
      }
    }
  }
    public static void printarr(int arr[] ) {
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }
  }

  public static void main(String[] args) {
    int arr[] = {1,4,1,3,2,4,3,7};
   countsort(arr);
    printarr(arr);
  }
}
