package Assessment_2;
import java.util.*;
class Customer{
	private int id;
	private String name;
	private char gender;
	
	public Customer(int id,String name,char gender) {
		this.id=id;
		this.name=name;
		this.gender=gender;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public char getGender() {
		return gender;
	}
	@Override
	public String toString() {
		return name + "(" + id + ")";
	}
}

class Account{
	private int id;
	Customer customer;
	private double balance=0.0;
	public Account(int id,Customer customer,double balance) {
		this.id=id;
		this.customer=customer;
		this.balance=balance;
	}
	public Account(int id,Customer customer) {
		this.id=id;
		this.customer=customer;
	}
	public int getId() {
		return id;
	}
	public Customer getCustomer() {
		return customer;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance=balance;
	}
	@Override
	public String toString() {
		return customer.toString() + " balance=$" + String.format("%.2f", balance);
	}
	public String getCustomerName(String name) {
		return name;
	}
	public void deposite(double amount) {
		balance=balance+amount;
		System.out.println("AMOUNT DEPOSITED SUCESSFULLY!!");
	}
	public void withdraw(double amount) {
		if(balance>=amount) {
		balance=balance-amount;
		System.out.println("THE TRANSACTION  IS SUCCESSFUL!");
		}
		else
			System.out.println("AMOUNT WITHDRAWN EXCEEDS THE CURRENT BALANCE! ");
	}
}
public class Question1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Customer customer=new Customer(901233,"PETER",'M');
		Account account=new Account(3456,customer,0.0);
		System.out.println("ACCOUNT DETAILS");
		System.out.println("ACCOUNT_ID " + account.getId());
		System.out.println("CUSTOMER_ID " + customer.getId());
		System.out.println("CUSTOMER_NAME : " + customer.getName());
		System.out.println("CUSTOMER_GENDER : " + customer.getGender());
		System.out.println("ACCOUNT_BALANCE : " + account.getBalance());
		System.out.println("PLEASE SELECT ONE OPTION FROM BELOW"+ "1.WITHDRAW\n"+ "2. DEPOSIT\n"+ "3. CHECK BALANCE\n"+ "4. EXIT\n");
	    int opt=sc.nextInt();
		switch(opt) {
		case 1:{
			System.out.println("ENTER AMOUNT TO WITHDRAW: ");
			int amt=sc.nextInt();
			account.withdraw(amt);
			break;
		}
		case 2:{
			System.out.println("ENTER AMOUNT TO DEPOSIT:");
			int DepositAmt=sc.nextInt();
			account.deposite(DepositAmt);
			break;
		}
		case 3:{
			System.out.println("CURRENT BALANCE:"+account.getBalance());
			break;
		}
		case 4:{
			System.out.println("THANK YOU FOR BANKING WITH US!!");
			break;
		}
		}
		
	}

}


