public class Fibonacci_Series {
    public static void main(String[] args) {
        int n = 10;
        int x = 1;
        int y = 2;
        int temp;
          System.out.print(x+","+y);
        for(int i=1 ; i <= n;i++){
            temp = x+y;
            x=y;
            y=temp;
            System.out.print(","+temp);
        }
    }
    
}
