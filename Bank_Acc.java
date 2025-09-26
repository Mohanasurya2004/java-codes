public class Bank_Acc {
    String acc_no;
    String acc_holder;
    int balance ;

    public Bank_Acc (String acc_no,String acc_holder ) {
        this(acc_no,acc_holder,2000);
    }

    public Bank_Acc(String acc_no, String acc_holder,int balance) {
        this.acc_no = acc_no;
        this.acc_holder = acc_holder;
        this.balance = balance;
    }

    public void printInfo() {

        System.out.println(acc_no + " " + acc_holder+" "+balance);
    }

    public static void main(String[] args) {
        Bank_Acc acc1 = new Bank_Acc("1132455","ferrari");

        Bank_Acc acc2 = new Bank_Acc("1969546", "Mustang",2500);

        acc1.printInfo();
        acc2.printInfo();
    }
}

