package com.example.productdemo;

import java.util.*;

public class App 
{
    public static void main( String[] args )
    {
    	ProductDAO dao=new ProductDAO();
    	Scanner sc = new Scanner(System.in);
    	int choice;
    	do {
    		
    		System.out.println("Product Management System");
    		System.out.println("Select an operation to perform");
    		System.out.println("1.Add Product");
    		System.out.println("2.Update Product");
    		System.out.println("3.Delete Product");
    		System.out.println("4.Display Products");
    		System.out.println("\nEnter your choice: ");
    		choice = sc.nextInt();
    		int id=0;
    		String name="shannu";
    		double price=50;
    		switch(choice) {
    		case 1:
    			System.out.println("Enter id ");
    			id=sc.nextInt() ;
    			sc.next();
    			System.out.println("Enter name ");
    			name=sc.nextLine();
    			System.out.println("Enter price ");
    			price=sc.nextDouble();
    			
    			Product product = new Product(id,name,price);
    			dao.save(product);
    			System.out.println("Saved Successfully");
    			break;
    		case 2:
    			System.out.println("Enter id ");
    			id=sc.nextInt() ;
    			sc.next();
    			System.out.println("Enter name ");
    			name=sc.nextLine();
    			System.out.println("Enter price ");
    			price=sc.nextDouble();
    			
    			Product product1 = new Product(id,name,price);
    			dao.update(product1);
    			System.out.println("Updated Successfully");
    			break;
    		case 3:
    			System.out.println("Enter id ");
    			id=sc.nextInt();
    			dao.delete(id);
    			System.out.println("Deleted Sucessfully");
    			break;
    		case 4:
    			System.out.println("All Products Details");
    			dao.findAll();
    			
    		}
    	}while (choice!=5);
    	
    	sc.close();
    }
}

