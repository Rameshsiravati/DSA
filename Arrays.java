
//         int a=5;
//         int b=3;
//         System.out.println(a);
//         System.out.println(b);
//         a=a+b;
//         System.out.println(a);
//         System.out.println(b);
//         b=a-b;
//         System.out.println(a);
//         System.out.println(b);
//         a=a-b;
//         System.out.println(a);
//         System.out.println(b);
//     }
// }
// 

// class Arrays{
//     public static void main(String[] args) {
//         String str1="listen";
//         String str2="silent";
//         String s1=str1.replaceAll("\\s","").toLowerCase();
//         String s2=str2.replaceAll("\\s","").toLowerCase();
//         if(s1.length()!=s2.length()){
//             System.out.println("Not...");
//         }
//         else{
//             char[] c1=s1.toCharArray();
//             char[] c2=s2.toCharArray();
//             Arrays.sort(c1);
//             Arrays.sort(c2);
//            Arrays.equals(c1,c2);
//         }
//     }
// }

// class Arrays{
//     public static void main(String[] args) {
//         String str="This is an Example";
//         StringTokenizer token=new StringTokenizer(str);
//         System.out.println("Number of tokens:"+token.countTokens());
//     }
// }

// class Arrays{
//     public static void main(String[] args){
//         int[] ele={1,2,1,2,2,1,2,3,3};
//         HashMap<Integer,Integer> hs=new HashMap<>();
//         for(int i:ele){
//             if(hs.containsKey(i)){
//                 hs.put(i,hs.get(i)+1);
//             }
//             else{
//                 hs.put(i,1);
//             }
//         }
//         System.out.println("Frequencies are:");
//         for(Map.Entry<Integer,Integer> entry:hs.entrySet()){
//             System.out.println("KEY is:"+entry.getKey()+"Value is:"+entry.getValue());
//         }
//     }
// }
class Arrays{
    public static void main(String[] args){
         
         for(int i=1;i<=5;i++){
            for(int s=1;s<=5-i;s++){
                System.out.print(" ");
            }
            System.out.print("Key1");
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.print("Key2");
            System.out.println();
            }
        }
}


