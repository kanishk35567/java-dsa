public class quick{
    public static void printarr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]+"");

            
        }
        System.out.println("");
    }
    public static void quick(int arr[], int si, int ei) {
        if (si>=ei) {
            return;

        }
        int pidx = partition(arr,si,ei);
        quick(arr,si,pidx-1);
        quick(arr,pidx+1,ei);
    }
    public static int partition(int arr[], int si, int ei) {
        int pivot = arr[ei];
        int i = si-1;
        for (int j = si; j < ei; j++) {
            if (arr[j]<=pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        i++;
        int temp = arr[i];
        arr[i] = arr[ei];
        arr[ei] = temp;
        return i;
    }
    public static void main(String[] args) {
        int arr[] = {6,3,9,8,2,5};
        quick(arr,0,arr.length-1);
        printarr(arr);
    }
}