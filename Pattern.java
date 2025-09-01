public class Pattern {
    public static void print1(int n){
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if(i%2==0){
                count = 0;
            }else{
                count = 1;
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(count);
                count = 1 - count;
            }
            System.out.println();
        }
    }
    public static void print2(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j);
            }
            for(int k=1;k<=2*(n-i); k++){
                System.out.print(" ");
            }
            for(int l=i; l>=1; l--){
                System.out.print(l);
            }
            System.out.println();
        }
    }
    public static void print3(int n){
        int count=0;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                count++;
                System.out.print(count+ " ");
            }
        
            System.out.println();
        }
    }   
    public static void print4(int n){
        for(int i=1; i<=n; i++){
            int ascii = 96;
            for(int j=1; j<=i; j++){
                ascii++;
                char ch = (char) ascii;
                System.out.print(ch);
            }
            System.out.println();
    }
}
    public static void print5(int n){
        for(int i=0; i<n; i++){
            int ascii = 64;
            for(int j=1; j<=n-i; j++){
                ascii++;
                char ch = (char) ascii;
                System.out.print(ch);
            }
            System.out.println();
        }
    }
    public static void print6(int n){
        for(int i=0; i<n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("*");
            }
            for(int j=1; j<=2*i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=n-i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=1; i<=n; i++){
            for(int j =1; j<=i; j++){
                System.out.print("*");
            }
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
    public static void print7(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                if(i==1 || i==n || j==1 || j==n){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void print8(int n){
        for(int i=0; i<2*n-1; i++){
            for(int j=0; j<2*n-1; j++){
                int top = i;
                int left = j;
                int right = (2*n-2) - j;
                int bottom = (2*n-2) - i;
                System.out.print(n - Math.min(Math.min(top, bottom), Math.min(left, right)));
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int n = 5;
        //print1(n);
        //print2(n);
        //print3(n);
        //print4(n);
        //print5(n);
        //print6(n);
        //print7(n);
        //print8(n);
    }
}

