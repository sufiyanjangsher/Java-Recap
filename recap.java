//1.Print numbers from 1 to 100.
// class recap{
//     public static void main(String arg[]){
//     for(int i=1;i<=100;i++){
//         System.out.println(i);
//     }
    
//     }
// }







//2.Print sum of first N natural numbers.
// import java.util.Scanner;
// class recap{
//     public static void main(String arg[]){
//     Scanner sc=new Scanner(System.in);
//     int n=sc.nextInt();
//     int a=0;
//     for(int i=1;i<=n;i++){
//     a=a+i;
//     }
//     System.out.println(a);
//     }
// }






//3.Find largest of 3 numbers.
// import java.util.Scanner;
// class recap{
//     public static void main(String arg[]){
//     Scanner sc=new Scanner(System.in);
//     int a=sc.nextInt();
//     int b=sc.nextInt();
//     int c=sc.nextInt();
//     if(a>b && a>c){
//         System.out.println(a);
//     }
//     else if(b>c && b>a){
//         System.out.println(b);
//     }
//     else {
//         System.out.println(c);
//     }
//     }
// }







//4.Reverse a String.
// import java.util.Scanner;
// class recap{
//     public static void main(String arg[]){
//     Scanner sc=new Scanner(System.in);
//    StringBuilder name=new StringBuilder(sc.next());
//    for(int i=0;i<=name.length()/2;i++){
//     int f=i;
//     int b=name.length()-1-i;
//     char fc=name.charAt(f);
//     char bc=name.charAt(b);
//     name.setCharAt(f,bc);
//     name.setCharAt(b,fc);

//    }
//    System.out.println(name);
//     }
// }






//5.Count vowels in a String.
// import java.util.Scanner;
// class recap{
//     public static void main(String arg[]){
//     Scanner sc=new Scanner(System.in);

//    StringBuilder name=new StringBuilder(sc.next());
//    int count=0;
//    for(int i=0;i<name.length();i++){
//     char ch=name.charAt(i);
//     if(ch == 'a' || ch== 'e' || ch=='i' || ch=='o' ||ch== 'u'){
//         count++;

//     }
//    }
//    System.out.println(count);
  

//    }
  
//     }




 //6.Find maximum element in an array.
//  import java.util.Scanner;
//  class recap{
//     public static void main(String arg[]){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int max[]= new int[n];
        
//         for(int i=0;i<n;i++){
//             max[i]=sc.nextInt();
//         }
//         int maxnum=max[0];
//         for(int i=1;i<n;i++){
//             if(max[i]>max[0]){
//                 maxnum=max[i];
//             }
//         }
//         System.out.println(maxnum);
//     }
//  }







 //7.Find average of array elements.
//  import java.util.Scanner;
//  class recap{
//     public static void main(String arg[]){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int num[]= new int[n];
//         int sum=0;
        
//         for(int i=0;i<n;i++){
//             num[i]=sc.nextInt();
//             sum=sum+num[i];

//         }
//         int avg=sum/n;
//         System.out.println(avg);
//     }
//  }






//8.Create a method to check whether a number is even or odd.
// import java.util.Scanner;
// class recap{
//     public static void check(int n){
//         if(n%2==0){
//             System.out.println("even");

//         }
//         else {
//             System.out.println("odd");
//         }
//     }
//     public static void main(String arg[]){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         check(n);

//     }
// }






//9.Print multiplication table of a number.
// import java.util.Scanner;
// class recap{
//     public static void main(String arg[]){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int t=1;
//         for(int i=1;i<=10;i++){
//             t=n*i;
//             System.out.println(t);

//         }
//     }
// }





//10.Check whether a String is palindrome or not.
//method 1
// import java.util.Scanner;
// class recap{
//     public static void main(String arg[]){
//         Scanner sc=new Scanner(System.in);
//         StringBuilder word=new StringBuilder(sc.next());
//         StringBuilder rev=new StringBuilder(word);
//         for(int i=0;i<word.length()/2;i++){
//             int f=i;
//             int b=word.length()-1-i;
//             char fc=word.charAt(f);
//             char bc=word.charAt(b);
//             rev.setCharAt(f,bc);
//             rev.setCharAt(b,fc);
            
//         }
//         System.out.println(rev);
//         if(word.toString().equals(rev.toString())){
//             System.out.println("pakidrome");
//         }
//         else {
//             System.out.println("not");
//         }
//     }
// }


//method 2
import java.util.Scanner;

class recap{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);

        StringBuilder word = new StringBuilder(sc.next());

        boolean isPalindrome = true;

        for(int i = 0; i < word.length()/2; i++){
            int f = i;
            int b = word.length()-1-i;

            char fc = word.charAt(f);
            char bc = word.charAt(b);

            if(fc != bc){
                isPalindrome = false;
                break;
            }
        }

        if(isPalindrome){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
}