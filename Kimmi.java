import java.util.Scanner;
    class Kimmi{
        static int multiply(int a,int b,int c){
           return a*b*c;
         }
        public static void main(String[]args){
          Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1 number");
           int x=sc.nextInt();
        System.out.print("Enter 2 number");
           int y= sc.nextInt();
        System.out.print("Enter 3 number");
           int z=sc.nextInt();
       int result=multiply(x,y,z);
      System.out.println("Total= " +result);
     }
 }