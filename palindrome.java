public class palindrome {
    public static void main(String[] args) {
        String name = "Surya";
        String reverse = " ";
        for(int i = name.length()-1; i >=0;i--){
            reverse += name.charAt(i);
        }
        if(name.equals(reverse)){
            System.out.println("palindrome");

        }
        else{
            System.out.println("Not palindrome");
        }
    }
    
}
