public class Recurssion {
        // static int recFact(int n){
        //    if(n==0||n==1){
        //     return 1;
        //    }
        //    return n*recFact(n-1);
        // }
        // static int fibN(int n){
             
             
        //     if(n==1||n==2){
        //         return 1;
        //      }
        //      return fibN(n-1)+fibN(n-2);
            
        // }
        // public static void main(String[] args) {
        //       fibN(5);
        // }
        // static void firstNat(int n){
            
        //     if(n==0){
        //         return;
        //     }
        //     firstNat(n-1);
        //     System.out.println(n);
        // }
        // public static void main(String[] args) {
        //     firstNat(5);
        // }
        // static int count(int n){
             
        //     if(n==0){
        //         return 0;
        //     }
             
        //     return count(n/10)+1; 
        // }
        // public static void main(String[] args) {
        //     System.out.println(count(12345));
        // }
        // static int sumDigit(int n){
            
        //     if(n==0){
        //         return 0;
        //     }
            
        //     return sumDigit(n/10)+(n%10);
        // }
        // public static void main(String[] args) {
        //     System.out.println(sumDigit(1234));
        // }
        // static String revString(String str,String str1,int i){
            
        //     if(i<0){
        //         return str1;
        //     } 
        //     return revString(str,str1+str.charAt(i),i-1);
        // }
        // public static void main(String[] args) {
        //     String str="Ramesh";
        //     System.out.println(revString(str,"",str.length()-1));
        // }
        

        // static String reverseString(String str, String rev, int i) {
        //     if (i < 0) {
        //         return rev;
        //     }
        //     return reverseString(str, rev + str.charAt(i), i - 1);
        // }

        // static boolean isPalindrome(String str) {
        //     String reversed = reverseString(str, "", str.length() - 1);
        //     return str.equals(reversed);
        // }

        // public static void main(String[] args) {
        //     String str = "Ramesh";
        //     System.out.println(isPalindrome(str));  
        // }
        // static int sumArray(int[] arr,int i){
        //     if(i<0){
        //         return 0;
        //     }
        //     return sumArray(arr,i-1)+arr[i];
        // }
        // public static void main(String[] args) {
        //     int [] arr={1,2,3,4};
            
        //     System.out.println(sumArray(arr,arr.length-1));
        // }
        // static int jos(int n,int k){
        //     if(n==0){
        //         return 0;
        //     }
        //     return (jos(n-1,k)+k) %n;
        //    }
        // public static void main(String[] args) {
        //     System.out.println(jos(7,3));
        // }
        // static void balancedParathesis(char[] ch,int n,int i,int open,int close){
        //     if(i==ch.length){
        //         System.out.println(ch);
        //     }
        //     if(open<n){
        //         ch[i]='(';
        //         balancedParathesis(ch, n, i+1, open+1, close);
        //     }
        //     if(close<open){
        //         ch[i]=')';
        //         balancedParathesis(ch, n, i+1, open, close+1);
        //     }

        // }
        // public static void main(String[] args) {
        //     Scanner sc=new Scanner(System.in);
        //     int n=sc.nextInt();
        //    char[] ch=new char[n*2];
        //     balancedParathesis(ch,n,0,0,0);
        // }
        // static void subSeq(String abc, String ans){
        //     if(abc.length()==0){
        //         System.out.println(ans);
        //         return;
        //     }
        //     subSeq(abc.substring(1),ans+abc.charAt(0));
        //     subSeq(abc.substring(1),ans);
        // }
        // public static void main(String[] args) {
        //     String str="abc";
        //     subSeq(str,"");
        // }{

        //   static int powOf2(int n, int p){
        //     if (p == 0) {
        //         return 1;
        //     }
        //     return n * powOf2(n, p - 1);
        // }

        // public static void main(String[] args) {
        //     int n = 5;
        //     int p = 8;
        //     System.out.println(powOf2(n, p));
        // }
        // static int subSetSum(int[] arr,int sum,int i){
            
        //     if(sum==0){
        //         return 1;
        //     }
        //     if(sum<0){
        //         return 0;
        //     }
        //     if(i==arr.length){
        //         return 0;
        //     }
        //     return (subSetSum(arr,sum-arr[i],i+1))+(subSetSum(arr,sum,i+1));
        // }
        // public static void main(String[] args) {
        //     int[] arr={10,20,15,5};
        //     System.out.println(subSetSum(arr,25,0));
        // }
        // static boolean luckyNum(int n,int counter){
        //     if(n%counter==0){
        //         return false;
        //     }
        //     if(n<counter){
        //         return true;
        //     }
        //     return luckyNum(n%counter,counter+1);
        // }
        // public static void main(String[] args) {
        //     System.out.println(luckyNum(13,2));
        // }
        // static int ropeProblem(int n,int a ,int b,int c){
        //     int peice=0;
        //     if(n==0){
        //         return 0;
        //     }
        //     if(n<0){
        //         return -1;
        //     }
        //     int temp1=ropeProblem(n-a,5,8,7);
        //     int temp2=ropeProblem(n-b,5,8,7);
        //     int temp3=ropeProblem(n-c,5,8,7);
        //     peice=Math.max(temp3,Math.max(temp1,temp2));
        //     if(peice<0){
        //         return -1;
        //     }
        //     return peice+1;
            
        // }
        // public static void main(String[] args) {
        //     System.out.println(ropeProblem(15,5,8,7));
        // }
        // static void printPermutate(char[]  ch,int index){
        //     if(index==ch.length){
        //         System.out.println(ch);
        //         return;
        //     }
        //     for(int i=index;i<ch.length;i++){
        //         char temp=ch[i];
        //         ch[i]=ch[index];
        //         ch[index]=temp;

        //         printPermutate(ch,index+1);

        //          temp=ch[i];
        //         ch[i]=ch[index];
        //         ch[index]=temp;
        //     } 
        // }
        // public static void main(String[] args) {
        //     String str="ABC";
        //     printPermutate(str.toCharArray(), 0);
        // }
}
