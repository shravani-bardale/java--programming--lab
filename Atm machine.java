
class Account{

    private int accountNo;
    private String accountHolderName;
    private double balance;

    static int atmUser;
    static {
        atmUser=0;
        System.out.println("ATM system stored");
    }
    //getter method

    public int getAccountNo() {
        return accountNo;
    }
    public String getAccountHoldername(){
        return accountHolderName;
    }
        public double getBalance(){
            return balance;
        
        }
        // to display user count
        static void displayusercount(){
            System.out.println("Total no. of users: "+atmUser); 

        
        }
        // deposite method
        public void deposite(double amount){
            if (amount <=0) {
                System.out.println("Invalid Choice");
                

            }
        }


}