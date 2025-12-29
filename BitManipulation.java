class BitManipulation{
    // static void decimalToBinary(int n){
    //     String str="";
    //     while(n>=1){
    //         int temp=n%2;
    //         n=n/2;
    //         str=temp+str;
    //     }
    //     System.out.println(str);
    // }
    // public static void main(String[] args){
    //     Scanner sc=new Scanner(System.in);
    //     int n=sc.nextInt();
    //     decimalToBinary(n);
    // }
    // static int binaryToDecimal(String s){
    //         int result=0;
    //         int powOf2=1;
    //         for(int i=s.length()-1;i>=0;i--){
    //             if(s.charAt(i)=='1'){
    //                 result=result+powOf2;
                   
    //             }
    //              powOf2=powOf2*2;
    //         }
    //         return result;
    // }
    // public static void main(String[] args){
    //     Scanner sc=new Scanner(System.in);
    //      String s=sc.next();
    //       System.out.println(binaryToDecimal(s));
    // }
    // static int posOfRMB(int n){
    //     int pos=0;
    //     int checkMask=1;
    //     while((n & checkMask)==0){
    //        checkMask= checkMask<<1;
    //        pos++;

    //     }
    //     return pos+1;
    // }
    //  public static void main(String[] args){
    //     Scanner sc=new Scanner(System.in);
    //     int n=sc.nextInt();
    //     System.out.println(posOfRMB(n));

    //  }
    // static String decimalToBinary(int n){
    //     String str="";
    //     while(n>=1){
    //         int temp=n%2;
    //         n=n/2;
    //         str=temp+str;
    //     }
    //     return str;
    // }
    // static int retSetBits(int n){
    //     int count=0;
    //     if(n>=1){
            
    //         String str=decimalToBinary(n);
    //         for (int i = 0; i < str.length(); i++) {
    //             char ch=str.charAt(i);
    //              if(ch=='1")){
    //                 count++;
    //              }
    //             return count;
    //         }
    //        return count;

    //     }
         
    
    //  public static void main(String[] args){
    //     Scanner sc=new Scanner(System.in);
    //     int n=sc.nextInt();
    //     System.out.println(retSetBits(n));
    //  }
    // static int countSetBit(int n){
    //     int count=0;
    //     while(n>0){
    //         n=(n&(n-1));
    //         count++;
    //     }
    //     return count;
    // }
    // public static void main(String[] args){
    //     Scanner sc = new Scanner(System.in);
    //     int n=sc.nextInt();
    //     System.out.println(countSetBit(n));
    // }
      
      
    // static boolean isPowOf2(int n){
    //     int count=0;
    //     for(int i=0;i<n;i++){

    //     }
 
    // }
    // public static void main(String[] args) {
    //     Scanner sc=new Scanner(System.in);
    //     int n=sc.nextInt();
    // }
    // static void lonelyInteger(int[] arr){
    //     int result=0;
    //     for(int i=0;i<arr.length;i++){
    //         result=result^arr[i];
    //     }
    //     System.out.println(result);
    // }
    // public static void main(String[] args) {
    //     int[] arr={1,1,2,3,3};
    //     lonelyInteger(arr);
         
    // }
    // static void maxPair(int[] arr){
      
    //     int maxValue=0;
    //     int temp=0;
    //     for(int i=0;i<arr.length;i++){
    //           for(int j=i+1;i<arr.length;i++){
    //             if((arr[i] & arr[j])>maxValue){
    //                 maxValue=arr[i] & arr[j];
    //             }
    //           }
    //     }
    //     System.out.println(maxValue);
    // }
    // public static void main(String[] args) {
    //     int[] arr={16,9,6,13};
    //     maxPair(arr);
    // }
    //     static String decimalToBinary(int n){
    //          String str="";
    //          while(n>=1){
    //              int temp=n%2;
    //             n=n/2;
    //              str=temp+str;
    //                  }
    //          return str;
    //      }
    //     static void revBit(int n){
    //         String rev=decimalToBinary(n);
    //         int l=0;
    //         int f=rev.length()-1;
    //         while(l<=f){
    //             if((n & (1<<f)) !=0){
    //                 rev= (rev | (1<<l));
    //             }
    //             if(( n & (1<<l)) !=0){
    //                 rev=(rev| (1<<f));
    //             }
    //             f--;
    //             l++;
    //         }
    //         System.out.println(rev);
    //     }
    //     public static void main(String[] args) {
    //         revBit(101);
    //     }
    // }
}