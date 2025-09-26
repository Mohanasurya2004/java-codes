public class FibonacciSeries {
    public static void main(String[] args) {
        int terms = 12 ;
        int first = 1 ,second =2 ;
        System.out.println("Fibonacci series:"+first+","+second);

        for(int i =3;i<=terms;i++){
            int next = first + second;
            System.out.println(next);
            first = second;
            second = next;
        }
    }
}
