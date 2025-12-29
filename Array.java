import java.util.*;
public class Array {
//     static boolean ProfesAngry(int[] arr,int k){
//         int n=arr.length;
//         int count=0;
//         for (int i = 0; i < arr.length; i++) {
//             if(arr[i]<=0){
//                 count++;
//             }
//             if(count<k){
//                 return true;
//             }
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//         int[] arr={-2,-1,0,1,2};
//         int k=3;
//         System.out.println(ProfesAngry(arr,k));
//     }
// static int secondLargest(int[] arr){
//     int secondLargest=Integer.MIN_VALUE;
//     int firstLargest=Integer.MIN_VALUE;
//     for(int i=0;i<arr.length;i++){
//         if(firstLargest<arr[i]){
//             secondLargest=firstLargest;
//             firstLargest=arr[i];
//         }
//         if(firstLargest>arr[i] && secondLargest<arr[i]){
//             secondLargest=arr[i];
//         }
//     }
//     return secondLargest;
// }


// public static void main(String[] args) {
//     int[] arr={2,1,3,4,5,5,6,6,7};
//     System.out.println(secondLargest(arr));

// }
// static int secondSmallest(int[] arr){
//     int secondSmallest=Integer.MAX_VALUE;
//     int firstSmallest=Integer.MAX_VALUE;
//     for(int i=0;i<arr.length;i++){
//         if(arr[i]<firstSmallest){
//             secondSmallest=firstSmallest;
//             firstSmallest=arr[i];
//         }
//         else if(arr[i] > firstSmallest && arr[i] < secondSmallest){
//             secondSmallest=arr[i];
//         }
//     }
//     return secondSmallest;
// }
// public static void main(String[] args) {
//     int[] arr={1,32,4,1,2,3};
//     System.out.println(secondSmallest(arr));
// }
// static boolean checkSorted(int[] arr){
//     int count=0;
//     for(int i=0;i<arr.length;i++){
//         if(arr[i]>arr[(i+1)%arr.length]){
//             count++;
//         }
//     }
//     return count<=1?true:false;
// }
// public static void main(String[] args) {
//     int[] arr={3,4,5,1,2};
//     System.out.println(checkSorted(arr));
// }
// static void moveZero(int[] nums){
//     ArrayList<Integer> a=new ArrayList<>();
//     int j=0;
//     for(int i=0;i<nums.length;i++){
//         if(nums[i]!=0){
//             int temp=nums[i];
//             nums[i]=nums[j];
//             nums[j]=temp;
//             j++;

//         }
//     }
// }
// public static void main(String[] args) {
//     int[] nums={1,0,2,0};
//         moveZero(nums);
//  }
// Function to find union of two sorted arrays using two pointers
// public List<Integer> findUnion(int[] arr1, int[] arr2, int n, int m) {
//     // List to store union elements
//     List<Integer> Union = new ArrayList<>();

//     // Initialize pointers
//     int i = 0, j = 0;

//     // Iterate while both arrays have elements
//     while (i < n && j < m) {
//         // If element in arr1 is smaller
//         if (arr1[i] < arr2[j]) {
//             // Add if empty or not duplicate
//             if (Union.isEmpty() || Union.get(Union.size() - 1) != arr1[i])
//                 Union.add(arr1[i]);
//             i++;  // Move pointer in arr1
//         }
//         // If element in arr2 is smaller
//         else if (arr2[j] < arr1[i]) {
//             // Add if empty or not duplicate
//             if (Union.isEmpty() || Union.get(Union.size() - 1) != arr2[j])
//                 Union.add(arr2[j]);
//             j++;  // Move pointer in arr2
//         }
//         else {
//             // Elements are equal, add once if not duplicate
//             if (Union.isEmpty() || Union.get(Union.size() - 1) != arr1[i])
//                 Union.add(arr1[i]);
//             i++; j++;  // Move both pointers
//         }
//     }

//     // Append remaining elements from arr1
//     while (i < n) {
//         if (Union.isEmpty() || Union.get(Union.size() - 1) != arr1[i])
//             Union.add(arr1[i]);
//         i++;
//     }

//     // Append remaining elements from arr2
//     while (j < m) {
//         if (Union.isEmpty() || Union.get(Union.size() - 1) != arr2[j])
//             Union.add(arr2[j]);
//         j++;
//     }

//     // Return the union list
//     return Union;
// }



// public static void main(String[] args) {
//     int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//     int[] arr2 = {2, 3, 4, 4, 5, 11, 12};
//     int n = arr1.length, m = arr2.length;

//    Array obj=new Array();
//     List<Integer> result = obj.findUnion(arr1, arr2, n, m);

//     System.out.print("Union of arr1 and arr2 is: ");
//     for (int val : result) System.out.print(val + " ");
// }


// static int maxOnes(int[] arr){
//     int maxCount=0;
//     int count=0;
//     int i=0;
//         for(int j=i;j<arr.length;j++){
//             if(arr[j]==1){
//                 count++;
//             }
//             else{
//                 count=0;
//                 i=j;
//             }
//             maxCount=Math.max(maxCount,count);
//         }

//     return maxCount;
// }
// public static void main(String[] args) {
//     int[] arr={1,1,0,1,1,1,0,1,1,1,1,1,1,1};
//     System.out.println(maxOnes(arr));
// }
// static int numberOne(int[] arr){
//     int xor1=0;
//     for(int i=0;i<arr.length;i++){
//         xor1=xor1^arr[i];
//     }
//     return xor1;
// }
// public static void main(String[] args) {
//     int[] arr={1,1,2};
//     System.out.println(numberOne(arr));
// }
//    static int longestArray(int[] arr, int k) {
//     int sum = 0;
//     int maxLen = 0;
//     int i = 0;

//     for (int j = 0; j < arr.length; j++) {
//         sum += arr[j];

//         while (sum > k) {
//             sum -= arr[i];
//             i++;
//         }

//         maxLen = Math.max(maxLen, j - i + 1);
//     }

//     return maxLen;
// }

// public static void main(String[] args) {
//     int[] arr = {10, 5, 2, 7, 1, 9};
//     int k = 15;
//     System.out.println(longestArray(arr, k)); // Output: 4
// }


// static void generatePermutation(int[] nums){
//     int n=nums.length-1;
//     int i=n-2;
//     while(i>=0 && nums[i]>=nums[i+1]){
//         i--;
//     }
//     if(i>=0){
//         int j=n-1;
//         while(nums[j]<=nums[i]){
//             j--;
//         }
//         swap(nums,i,j);
//     }
//     reverse(nums,i+1,n-1);
// }
// private void swap(int[] nums,int left,int right){
//     int temp=nums[left];
//     nums[left]=nums[right];
//     nums[right]=temp;

// }
// private void reverse(int[] nums,int left,int right){
//     ate void swap(int[] nums,int left,int right){
//     int temp=nums[left];
//     nums[left]=nums[right];
//     nums[right]=temp;
//     left++;
//     right--;
// }
// public static void main(String[] args) {
//     int[] nums={1,2,3};
//     generatePermutation(nums);
// }




// static void learderArray(int[] arr){
//     ArrayList<Integer> a=new ArrayList<>();
//     int maxi=0;
//     for(int i=arr.length-1;i>=0;i--){
//         if(arr[i]>maxi){
//             a.add(arr[i]); 
//         }
//         maxi=Math.max(maxi,arr[i]);
//     }
//     System.out.println(a);
    
// }
// public static void main(String[] args) {
//     int[] arr={10,22,12,3,0,6};
//     learderArray(arr);
// }


// public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     // implement your logic here
//     int n=sc.nextInt();
//     int a=sc.nextInt();
//     int b=sc.nextInt();
//     commonMultiples(n,a,b);
// }

// public static void commonMultiples(int n, int a, int b) {
//    for(int i=1;i<=n;i++){
//     if(i%a==0 && i%b==0){
//         System.out.print(i+" ");
//     }
//    }
// }
}



