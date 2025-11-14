import java.util.Arrays;

public class MergeSortDescending {

    public static void mergeSortDesc(int[] arr,int left, int right) {
        if (left < right) {
            int mid = (left+right) /2;
            mergeSortDesc(arr, left, mid);
            mergeSortDesc(arr, mid + 1, right);
            mergeDesc(arr,left,mid,right);
        }
    }
    private static void mergeDesc(int[]arr,int left, int mid, int right){
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);

        int i = 0, j=0, k=left;
        //Untuk urrutan dari terbesar ke terkecil, bandingkan L[i] dan R[j] lalu ambil yang lebih besar
        while (i<n1 && j <n2) {
            if(L[i]>=R[j]){
                arr[k++]=L[i++];
            }else{
                arr[k++]=R[j++];
            }
        }
        while (i < n1) arr[k++]=L[i++];
        while (i < n2) arr[k++]=R[j++];    
    }

    public static void main(String[] args) {
        int[]arr = {34,-2,78,0,45,78,13,-10};
        System.out.println("Sebelum (Merge):");
        printArray(arr);

        mergeSortDesc(arr,0, arr.length-1);

        System.out.println("Sesudah (Merge, terbesar -> terkecil):");
        printArray(arr);
    }
    private static void printArray(int[]a){
        for (int v:a) System.out.print(v+"");
        System.out.println();
    }
}
