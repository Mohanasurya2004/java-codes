public class overloading {
    static void overload(int a,int b){
        System.out.println((a+b));
    }
    static void overload(int a,int b,int c){
        System.out.println((a-b-c));
    }
    public static void main(String[] args) {
        overload(5,10);
        overload(15,10,5);
    }
    
}
