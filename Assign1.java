import java.util.Scanner;

public class Assign1 {
    public static void main(String[] args) {
        int n;
       
        Scanner sc = new Scanner(System.in);

        // Input
        // System.out.print("Enter a number N: ");
        // n = sc.nextInt();

        // // Loop from 1 to N    Q1
        // for (int i = 1; i <= n; i++) {
        //     if (i % 2 == 0) {
        //         System.out.println(i + " - Even");
        //     } else {
        //         System.out.println(i + " - Odd");
        //     }
        // }
        // Q2
        // for (int i = 1; i <= 10; i++) {
        //     System.out.println(n*i);
        // }
        // Q3
    //   int  n1=sc.nextInt();
    //   int n2=sc.nextInt();
    //   for(int i=n1+1;i<n2;i++){
    //     if(i<=1)  continue;
    //     boolean prime=true;
    //     for(int j=2;j<i;j++){
    //         if(i%j==0){ prime=false;
    //             break;}
    //     }
    //     if(prime) System.out.println(i);
    //   }       
    // }

    // Q4
//     int x=27;
//     for(int i=1;i<=5;i++){
//         int j=sc.nextInt();
//         if(j==x){System.out.println("correct");
//             break;
//         }
//         else if(j<x){ System.out.println("to low");}
//         else if(j>x){System.out.println("to high");}
//     }
    
// }
   //Q5
      int n1=sc.nextInt();
      int n2=sc.nextInt();
      for(int i=n1+1;i<n2;i++){
       int temp=i;
       int sum=0;
       while(temp!=0){
        int fact=1;
        int j=temp%10;
        for(int k=1;k<=j;k++){
          fact*=k;
        }
        sum+=fact;
        temp/=10;
      }
        if(sum==i){System.out.println(i);}

        


       
           
    }}}


