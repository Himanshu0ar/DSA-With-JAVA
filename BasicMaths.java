import java.util.Scanner;
public class BasicMaths{

    public static void CountNum(int n){
        // int count = 0;
        // while(n>0){
        //     n = n/10;
        //     count++;
        // }

        //or

        int count = (int)(Math.log10(n))+1;
        System.out.println(count);
    }
    public static void Reverse(int n){
        int rev = 0;
        while(n>0){
            int lastdigit = n%10;
            rev = rev*10 +lastdigit;
            n = (int)(n/10);
        }
        System.out.println(rev);

    }
    public static void Palendrome(int n){
        int rev = 0;
        int lstdgt = 0;
        int orignal = n;
    while(n>0){
        lstdgt = n % 10;
        rev = rev*10 +lstdgt;
        n = n/10;
    }    
    if (orignal == rev){
        System.out.println("Palendrome");
    }    
    else{
        System.out.println("Not a Palendrome");
    }
}


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //CountNum(n);     //TC:- O(log10 n)
        //Reverse(n);
        //Palendrome(n);
        Armstrong(n);

    }
}



