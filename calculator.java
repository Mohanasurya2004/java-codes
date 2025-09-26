public class calculator {
     static void add(int x,int y) {
        System.out.println(x+y);
        
    }
    static void add(double x,double y){
        System.out.println(x+y);
    }
    static void add(int x,int y,int z){
        System.out.println(x+y+z);
    }
    static void add(String fname,String lname){
        System.out.println(fname+lname);
    }
    public static void main(String[] args) {
        add(10,15);
        add(10,10d);
        add(10,10,10);
        add("Mohana","Surya");
    }
    
}
