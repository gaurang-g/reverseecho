 package bankapp1;
import java.util.Scanner;
import java.util.ArrayList;


/**
 *
 * @author shree
 */
public class BankApp1
{
    static String name ;
    static int pin ;
    static double balance;
    static long contact;
    static final long ACCOUNT_NUMBER = 1254_1542_1236l;
    static final String  ISFCCODE = "LCF00001";
    static ArrayList<String>transactions = new ArrayList<>();
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        welcomeloop:
        for(;;)
        {
            System.out.println("\n*****WELCOME*****");
            System.out.println("  ***LAXMI CHIT FUND***  ");
            System.out.println("1. LOGIN");
            System.out.println("2.  CREATE ACCOUNT");
            System.out.println("\n ENTER YOUR OPTION");
            int opt = sc.nextInt();
            switch(opt)
            {
                case 1 : 
                {
                    if (name == null)
                    {
                        System.out.println("\n CREATE YOOUR ACCOUNT FIRST");
                        continue;
                        
                    }
                    //loop runs 3 times
                    for(int i = 1, attempt = 3;i<=3; i++)
                    {
                        System.out.println(" \n LOGIN");
                        System.out.println("CONTACT");
                        long usercontact = sc.nextLong();
                        System.out.println("PIN :");
                        int userpin = sc.nextInt();
                        if(contact ==usercontact && pin==userpin)
                        {
                            homepage:
                            for(;;)
                            {
                                System.out.println("\n WELCOME TO HOME-PAGE");
                                System.out.println("1. DEPOSIT");
                                System.out.println("2. WITHDRAWAL");
                                System.out.println("3. BALANCE ENQUIRY");
                                System.out.println("4. TRANSACTIONS ");
                                System.out.println("5. LOGOUT");
                                System.out.println("\n ENTER YOUR OPTION");
                                int opt1 = sc.nextInt();
                                switch(opt1)
                                        {
                                    case 1 :
                                    {
                                        System.out.println("\n *****DEPOSIT MODULE*****");
                                        System.out.println("ENTER YOUR AMOUNT");
                                        double depamt = sc.nextDouble();
                                        balance+= depamt;
                                        transactions.add("DEPOSIT : "+depamt);
                                        System.out.println("\n AMOUNT DEPOSITED SUCCESFULLY>>>!");
                                        break;
                                        
                                    }
                                    case 2:
                                    {
                                        System.out.println("\n WITHDRWAL MODULE");
                                        System.out.println("ENTER AN AMOUNT");                                    }
                                        double withdrwamt = sc.nextDouble();
                                        System.out.println("ENTER YOUR PIN");
                                        int userpin1 = sc.nextInt();
                                        if(userpin1==pin)
                                        {
                                            if(withdrwamt <= balance)
                                            {
                                                balance -= withdrwamt;
                                                transactions.add("withdraw : "+withdrwamt);
                                                System.out.println("\n AMOUNT DEBITED SUCCESFULLY>>>>>>>>>>>>!");
                                            }
                                            else
                                            {
                                                System.out.println("\n INSUFFICIENT FUNDS>>>!");
                                            }
                                                                       
                                        }
                                        else
                                        {
                                            System.out.println("\n INVALID PIN");
                                            break;
                                            
                                            
                                            }
                                    case 3:
                                    {
                                        System.out.println("\nBALANCE ENQUIRY MODULE");
                                        System.out.println("ENTER YOUR PIN :");
                                        int  userpin2 = sc.nextInt();
                                        if(userpin2==userpin)
                                        {
                                            System.out.println("YOUR AVAILABLE BALANCE :"+balance +"cr");
                                            
                                        }else
                                        {
                                            System.out.println("\n INVALID PIN");
                                            
                                        }
                                        break;
                                        }
                                    case 4 :
                                    {
                                        System.out.println(" \n TRANSACTIION MOUDULE");
                                        for(String ele :transactions )
                                        {
                                            System.out.println(ele);
                                            
                                        }
                                        break;
                                    }
                                    case 5 : 
                                    {
                                        System.out.println("\n***THANK YOU>>>!");
                                        continue welcomeloop;
                                        
                                    }
                                    default :
                                    {
                                        System.out.println("\n INVALID OPTION");
                                    }
                                }
                            }
                        }
                        else
                        {
                            System.out.println("INVALID CREDENTIALS");
                            System.out.println("ATTEMPTS LEFT : "+ --attempt);
                            
                        }
                    }
                    System.out.println("\n YOUR ACCOUNT HAS BEEN BLOCKED FOR 24 HRS ");
                    System.exit(0);
                    break;
                    
                }
                case 2 :
                {
                    if(name!= null)
                    {
                        System.out.println("\n ACCOUNT ALREADY EXIST");
                        continue welcomeloop;
                        
                    }
                    System.out.println("*****ACCOUNT CREATION*****");
                    System.out.println("NAME:");
                    name = new Scanner(System.in). nextLine();
                    System.out.println("PIN  :");
                    pin = sc.nextInt();
                    System.out.println("CONTACT :");
                    contact = sc.nextLong();
                    System.out.println("BALANCE :");
                    balance =sc.nextDouble();
                    transactions.add("DEPOSIT (CREATION) : " +balance+"cr");
                    System.out.println("\n ACCOUNT CREATED SUCCESFULLY");
                    break;                  
                }
                default :
                {
                    System.out.println("\n INVALID OPTION");
                }
            }
        }
    }
}