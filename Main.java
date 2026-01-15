package food;

import java.util.Scanner;
import java.util.ArrayList;

interface Billable{
	double calculatebill();
}

abstract class Person{
	private int personid;
	private String personname;
	
	static String restuarentname="Foodie Express : ";
	
	Person(int personid,String personname){
		this.personid=personid;
		this.personname=personname;
	}
	public int getId() {
		return personid;
	}
	public String getName() {
		return personname;
	}
	abstract public String getdetails();
}

class Customer extends Person{
	Customer(int personid,String personname){
		super(personid,personname);
	}
	@Override
	public String getdetails() {
		return "Customername =  "+getName()+
				"| Customerid = "+getId();
	}	
}

class Fooditem{
	private int foodid;
	private String foodname;
	private double price;
	
	Fooditem(int foodid,String foodname,double price){
		this.foodid=foodid;
		this.foodname=foodname;
		this.price=price;
	}
	public int getFoodId(){
		return foodid;
	}
	public String getFoodName() {
		return foodname;
	}
	public double getPrice() {
		return price;
	}
	public String getdetails() {
		return "Foodid=  "+foodid+
				"|  Foodname=  "+foodname+
				"| price =  "+price;
		
	}
}

class Order implements Billable{
	private Customer customer;
	private Fooditem food;
	private int quantity;
	
	Order(Customer customer,Fooditem food, int quantity){
		this.customer=customer;
		this.food=food;
		this.quantity=quantity;
	}
	public Customer getCustomer() {
		return customer;
	}
	@Override
	public double calculatebill() {
		return food.getPrice()*quantity;
	}
	public String getdetails() {
		return "Customername=  "+customer.getName()+
				"| Order Food =  "+food.getFoodName()+
				"| Quantity =  "+quantity+
				"| Bill =  "+calculatebill();			
	}
}
public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		ArrayList<Customer>customers = new ArrayList<>();
		ArrayList<Fooditem>Fooditems = new ArrayList<>();
		ArrayList<Order>Orders = new ArrayList<>();
		
		while(true) {
		System.out.println("\n "+Person.restuarentname);
		System.out.println("1.Add customer  ");
		System.out.println("2.Add food item  ");
		System.out.println("3.Show all customer  ");
		System.out.println("4.Show food menu  ");
		System.out.println("5.Place order  ");
		System.out.println("6.Show all orders  ");
		System.out.println("7.Show orders of a indivudual customer ");
		System.out.println("8.Calculate customer bill  ");
		System.out.println("9.Exit  ");
		System.out.println("Enter your choice = ");
		
		try {
			int choice = sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1 :
				System.out.println("Enter customer id = ");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter customer name = ");
				String name = sc.nextLine();
				customers.add(new Customer(id,name));
				System.out.println("Customer added successfully");
				break;
			case 2:
				System.out.println("Enter food id = ");
				int fid = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter food name = ");
				String fname = sc.nextLine();
				System.out.println("Enter per quantity bill = ");
				double bill = sc.nextDouble();
				Fooditems.add(new Fooditem(fid,fname,bill));
				System.out.println("Food added successfully");
				break;
			case 3:
				System.out.println("Showing all customers = ");
				for(Customer c: customers) {
					System.out.println(c.getdetails());
				}
				break;
			case 4:
				System.out.println("Showing all foods item = ");
				for(Fooditem f : Fooditems) {
					System.out.println(f.getdetails());
				}
				break;
			case 5:
				System.out.println("Enter Customer id = ");
				int oid = sc.nextInt();
				System.out.println("Enter food id = ");
				int ofid = sc.nextInt();
				System.out.println("Enter food quantity = ");
				int qnty = sc.nextInt();
				
				Customer co=null;
				Fooditem fo = null;
				for(Customer c : customers) {
					if(c.getId()==oid) {
						co=c;
					}
				}
				for (Fooditem f : Fooditems) {
					if(f.getFoodId()==ofid) {
						fo=f;
					}	
				}
				if(co!=null && fo!=null) {
					Orders.add(new Order(co,fo,qnty));
					System.out.println(" Order place successfully");
				}
				else {
					System.out.println("Invalid customer or foodid ");
				}
				break;
			case 6:
				System.out.println("Showing all orders ");
				for(Order o : Orders) {
					System.out.println(o.getdetails());
				}
				break;
			case 7:
				System.out.println("Enter customer id= ");
				int cid=sc.nextInt();
				sc.nextLine();
				boolean found =false;
				for(Order o1 :Orders) {
					if(o1.getCustomer().getId()==cid) {
						System.out.println(o1.getdetails());
						found=true;
					}
				}
				if(!found) {
					System.out.println("This customer given no order");
				}
				break;
			case 8:
				System.out.println("Enter customer id = ");
				int ids=sc.nextInt();
				double total = 0;
				for(Order o : Orders) {
					if(o.getCustomer().getId()==ids) {
						total+=o.calculatebill();
					}
				}
				System.out.println("Total bill of that Customer = "+total);
				break;
			case 9:
				System.out.println("Thank you so much for using foodie express");
				break;
				default:
					System.out.println("Invalid choice ");
					break;	
			}
		}
		catch(Exception e) {
			System.out.println("Input error! Try again");
            sc.nextLine(); 
		}
		
		}
	}
}
