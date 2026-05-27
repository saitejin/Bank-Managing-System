package operations;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import entity.Details;

public class Operations {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Configuration cfg = new Configuration();

        cfg.configure("hibernate.cfg.xml")
           .addAnnotatedClass(Details.class);

        org.hibernate.SessionFactory factory =
                cfg.buildSessionFactory();

        Session session = factory.openSession();

        while (true) {

            System.out.println("\n*** BANKING SYSTEM ***");

            System.out.println("1.Create Account");
            System.out.println("2.View Accounts");
            System.out.println("3.Deposit Money");
            System.out.println("4.Withdraw Money");
            System.out.println("5.Delete Account");
            System.out.println("6.View Balance");
            System.out.println("7.Account Validation");
            System.out.println("8.Exit");

            System.out.println("Enter Your Option");

            int choice = scanner.nextInt();

            // CREATE ACCOUNT

            if (choice == 1) {

                Transaction tx = session.beginTransaction();

                Details ac = new Details();

                System.out.println("Enter Account Number");
                ac.setaccountnumber(scanner.nextLong());

                System.out.println("Enter Balance Amount");
                ac.setaccountbalance(scanner.nextDouble());

                scanner.nextLine();

                System.out.println("Enter Customer Name");
                ac.setcustomername(scanner.nextLine());

                System.out.println("Enter Branch Name");
                ac.setBranchname(scanner.nextLine());

                session.save(ac);

                tx.commit();

                System.out.println("Account Created Successfully");
            }

            // VIEW ACCOUNTS

            else if (choice == 2) {

                Query<Details> query =
                        session.createQuery("from Details",
                                Details.class);

                List<Details> list = query.list();

                for (Details ac : list) {

                    System.out.println("--------------------------------");

                    System.out.println("Account Number : "  + ac.getaccountnumber());
                            
                    System.out.println("Customer Name : "  + ac.getcustomername());
                     
                    System.out.println("Balance : "  + ac.getaccountbalance());
                           
                    System.out.println("Branch : "  + ac.getBranchname());
                           
                }
            }

            // DEPOSIT MONEY

            else if (choice == 3) {

                Transaction tx = session.beginTransaction();

                System.out.println("Enter Account Number");
                long accNo = scanner.nextLong();

                Details ac = session.get(Details.class, accNo);

                if (ac == null) {

                    System.out.println("Account Not Found");

                    tx.rollback();

                    continue;
                }

                System.out.println("Enter Amount");
                double amount = scanner.nextDouble();

                ac.setaccountbalance(ac.getaccountbalance() + amount);

                session.update(ac);

                tx.commit();

                System.out.println("Deposited Successfully");
            }

            // WITHDRAW MONEY

            else if (choice == 4) {

                Transaction tx = session.beginTransaction();

                System.out.println("Enter Account Number");
                long accountnumber = scanner.nextLong();

                Details a =session.get(Details.class, accountnumber);

                if (a == null) {

                    System.out.println("Account Not Found");

                    tx.rollback();

                    continue;
                }

                System.out.println("Enter Amount");
                double amount = scanner.nextDouble();

                if (amount <= a.getaccountbalance()) {

                    a.setaccountbalance(a.getaccountbalance() - amount);

                    session.update(a);

                    tx.commit();

                    System.out.println(
                            "Withdrawal Successful!");

                    System.out.println( "Remaining Balance : " + a.getaccountbalance());
                }

                else {

                    System.out.println("Insufficient Balance!");

                    tx.rollback();
                }
            }

            // DELETE ACCOUNT

            else if (choice == 5) {

                Transaction tx = session.beginTransaction();

                System.out.println("Enter Account Number");

                long accNo = scanner.nextLong();

                Details a = session.get(Details.class, accNo);

                if (a == null) {

                    System.out.println("Account Not Found");

                    tx.rollback();
                }

                else {

                    session.delete(a);

                    tx.commit();

                    System.out.println(
                            "Account Deleted Successfully");
                }
            }
            
            //View Balance
            
            else if(choice == 6)
            {
                System.out.println("Enter Account Number");

                long accNo = scanner.nextLong();

                Details ac = session.get(Details.class, accNo);

                if(ac == null)
                {
       
                	System.out.println("Current Balance : " + ac.getaccountbalance());
                
                }
                else
                {
                	 System.out.println("Invalid Account!");
                }
            }
            
            //Account Validation
            
            else if(choice == 7)
            {
                System.out.println("Enter Account Number");

                long accNo = scanner.nextLong();

                Details ac = session.get(Details.class, accNo);

                if(ac == null)
                {
                	System.out.println("Account Validated Successfully");
                	System.out.println("Account holder name : " + ac.getcustomername());
                }
                else
                {
                    System.out.println("Account Not Found");
                }
                
            }
            

            // EXIT

            else if (choice == 8) {

                System.out.println("Thank You!");

                break;
            }

            else {

                System.out.println("Wrong Option!");
            }
        }

        session.close();
        factory.close();
        scanner.close();
     }
    }
        