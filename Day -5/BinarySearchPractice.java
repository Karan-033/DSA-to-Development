/*
  Use this sorted array
    int[] numbers = {5, 10, 15, 20, 25, 30, 35, 40, 45};
  - Search for 25.
  - Search for 99.
  - Print the returned indexes.
*/

public class BinarySearchPractice{
  static int binarySearch(int[] arr, int target){
    int low = 0;
    int high = arr.length - 1;
    while(low <= high){
      int mid = low + (high - low) / 2;
      if(arr[mid] == target){
        return mid;
      }
      else if(arr[mid] < target){
        low = mid + 1;
      }
      else{
        high = mid - 1;
      }
    }
    return - 1;
  }

  public static void main(String[] args){
    int[] numbers = {5, 10, 15, 20, 25, 30, 35, 40, 45};

    System.out.println(binarySearch(numbers, 25);
    System.out.println(binarySearch(numbers, 99);
  }
}
