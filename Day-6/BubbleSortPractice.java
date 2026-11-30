public class Main {
    static void bubbleSort(int[] arr) {

      int n = arr.length;
        for (int pass = 0; pass < n - 1; pass++) {
            for (int i = 0; i < n - 1 - pass; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
         
          for(int num : arr) System.out.print(num + " ");
          System.out.println();
        }
    }
    
    public static void main(String[] args){
        int[] numbers = {7, 4, 5, 2};
        bubbleSort(numbers);
    }

}
