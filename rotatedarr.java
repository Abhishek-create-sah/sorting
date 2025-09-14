public class rotatedarr {
  public static int searchRotatedarr(int arr[], int tar , int s , int e) {
    if (s > e) {
      return -1 ;
    }
    int mid = s + (e-s)/2 ;

    if (arr[mid] == tar) {
      return mid ;
    }

    if (arr[s] <= arr[mid]) {
      if (arr[s] <= tar && tar <= arr[mid]) {
        return searchRotatedarr(arr, tar, s, mid-1);
      }
      else{
        return searchRotatedarr(arr, tar, mid+1, e);
      }
    }
    else {
      if (arr[mid] <= tar && tar <= arr[e]) {
        return searchRotatedarr(arr, tar, mid+1, e);
      }
      else {
        return searchRotatedarr(arr, tar, s, mid-1);
      }
    }

  }

  public static void main(String[] args) {
    int arr[] = {4,5,6,7,0,1,2};
    int index = searchRotatedarr(arr, 0,0, arr.length-1);
    System.out.println(index);;
   
  }
}
