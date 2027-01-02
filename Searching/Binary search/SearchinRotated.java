import java.util.Scanner;
class SearchinRotated {
    static int search(int[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                return mid;
            }

            // Left half is sorted
            if (arr[low] <= arr[mid]) {
                if (key >= arr[low] && key < arr[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
            // Right half is sorted
            else {
                if (key > arr[mid] && key <= arr[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return -1;
    }
  public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int key = sc.nextInt();
    int N = sc.nextInt();
    int[] arr = new int[N];
    for(int i = 0; i<N ; i++){
      arr[i] = sc.nextInt();
    }
    System.out.println(search(arr,key));
    sc.close();
  }
}
