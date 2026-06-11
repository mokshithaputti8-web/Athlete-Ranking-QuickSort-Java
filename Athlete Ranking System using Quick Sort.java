import java.util.Scanner;

public class AthleteRanking {

    // Partition method for Quick Sort (descending order)
    public static int partition(int arr[], int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            if (arr[j] > pivot) { // descending order
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // Quick Sort recursive function
    public static void quickSort(int arr[], int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of athletes: ");
        int n = sc.nextInt();

        int scores[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Score " + (i + 1) + " : ");
            scores[i] = sc.nextInt();
        }

        System.out.print("\nScores Before Sorting: ");
        for (int score : scores) {
            System.out.print(score + " ");
        }

        quickSort(scores, 0, n - 1);

        System.out.println("\n\nATHLETE RANKINGS (Descending Order)");
        for (int i = 0; i < n; i++) {
            System.out.println("Rank " + (i + 1) + " -> Score : " + scores[i]);
        }

        sc.close();
    }
}
