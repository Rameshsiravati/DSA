import java.util.*;
public class Sorting {
    
    static List<Integer> selectionSort(int[] arr){
        ArrayList<Integer> a=new ArrayList<>();
        int mini=0;
        for(int i=0;i<arr.length;i++){
             
                if(arr[i]<arr[i+1]){
                    int temp=arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=temp;
                }
              mini= arr[i];
        }
        return a;
    }
    public static void main(String[] args) {
        int[] arr={2,4,5,1,3,6};
        System.out.println(selectionSort(arr));
    }
}
