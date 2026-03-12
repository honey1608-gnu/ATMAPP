import java.util.Scanner;
class ATM
{
    String name;
    private int pin=8866;
    String card;
    float inbal=0.0f;
    
    public ATM(String name,String card)
    {
        this.name=name;
        this.card=card;
    }
    
    
    public int getPin()
    {
        return this.pin;
        
    }
    
    public void setPin(int newpin)
    {
        this.pin=newpin;
        System.out.println("Now the new pin is: "+this.pin);
    }
    
    public void deposite(int upin,int amount)
    {
        if(upin==this.pin)
        {
            if(amount>0)
            {
                inbal+=amount;
                System.out.println("deposite success");
            }
            else{
                System.out.println("amount should be > then 0");
            }
        }
        else{
            System.out.println("Wrong Pin");
        }
    }
    
    public void withdraw(int upin,int amount)
    {
        if(upin==this.pin)
        {
            if(amount<=inbal)
            {
                inbal-=amount;
                System.out.println("Amount Debited Success: "+amount);
            }
            else{
                System.out.println("Insufficient Balance");
            }
        }
        else{
            System.out.println("Incorrect pin");
        }
        
    }
    
    public void checkBalance(int upin)
    {
        if(upin==this.pin)
        {
            System.out.println("The Balance is: "+this.inbal);    
        }
        else{
            System.out.println("Incorrect Pin");
        }
        
        
        
    }
    
    
    
    
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        
        
        ATM sbi = new ATM("Umer","Debit");
        
        
        boolean d=true;
        while(d)
        {
            System.out.println("1. Deposite");
            System.out.println("2. Withdraw");
            System.out.println("3. ChangePin");
            System.out.println("4. CheckBalance");
            System.out.println("5. CheckPin");
            
            int choice=sc.nextInt();
            switch(choice)
            {
                case 1: sbi.deposite(6655,5000);
                break;
                
                case 2: sbi.withdraw(6655,1000);
                break;
                
                case 3: sbi.setPin(6655);
                break;
                
                case 4: sbi.checkBalance(6655);
                break;
                
                case 5: System.out.println("The new pin is: "+sbi.getPin());
                break;
         
                default:
                d=false;
                break;
            } 
        }
        System.out.println(sbi.getPin());
    }  
}