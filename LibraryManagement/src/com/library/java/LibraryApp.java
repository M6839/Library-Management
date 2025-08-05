package com.library.java;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class LibraryApp {
	private static Scanner sc =new Scanner(System.in);
	
	public static void main(String[] args) {
		int choice;
		
		do{
			System.out.println("------------------Library management CRUD ----------------------------");
			System.out.println("1.Add Book (create)");
			System.out.println("2.View all Books (Read)");
			System.out.println("3.Search a book by Id (Read)");
			System.out.println("4.Update Book (Update)");
			System.out.println("5.Delete Book (Delete)");
			System.out.println("6.Exit---");
			System.out.print("Choose an option: ");
			choice=sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1: addBook();  break;
			case 2: viewAllBooks(); break;
			case 3: searchById(); break;
			case 4: update(); break;
			case 5: delete(); break;
			case 6: System.out.println("Exit ------"); break;
			default:System.out.println("Invalid choice");
			}
		}while(choice!=6);
	}
	
	private static void addBook() {
		System.out.println("Add new book");
		System.out.println("Enter book title: ");
		String title=sc.nextLine();
		System.out.println("Enter author name: ");
		String author =sc.nextLine();
		System.out.println("Enter book price: ");
		double price=sc.nextDouble();
		
		try(Connection conn = DBConnection.getConnection()) {
			String sql="INSERT INTO Books (title,author,price) VALUES (?,?,?)";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setString(1,title);
			ps.setString(2, author);
			ps.setDouble(3, price);
			
			int rows=ps.executeUpdate();
			System.out.println(rows>0?"Book added successfully":"Failed to add");
			
		}
		catch(SQLException e) {
			System.out.println("Error: "+e.getMessage());
			
		}
		
	}
	
	private static void viewAllBooks() {
		System.out.println("All Books: ");
		try(Connection conn = DBConnection.getConnection()){
			String sql="SELECT * FROM Books";
			Statement st=conn.createStatement();
			ResultSet rs=st.executeQuery(sql);
			
			while(rs.next()) {
				Book b=new Book(rs.getInt("id"),rs.getString("title"),rs.getString("author"),rs.getDouble("price"));
				System.out.println(b);
			}
			
		}
		catch(SQLException e) {
			System.out.println("Error: "+e.getMessage());
			
		}
		
	}
	
	private static void searchById() {
		System.out.print("\nEnter Book Id: ");
		int id=sc.nextInt();		
		try(Connection conn = DBConnection.getConnection()){
			String sql="SELECT * FROM Books WHERE id = ?";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs=ps.executeQuery();
			
			if(rs.next()) {
				Book b=new Book(rs.getInt("id"),rs.getString("title"),rs.getString("author"),rs.getDouble("price"));
				System.out.println(b);
			}
			else {
				System.out.println("Book is not found");
			}
			
		}
		catch(SQLException e) {
			System.out.println("Error: "+e.getMessage());
			
		}
		
	}
	private static void update() {
		System.out.print("\n Enter Book Id to update: ");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.print("Enter new book title: ");
		String title=sc.nextLine();
		System.out.print("Enter new book author: ");
		String author=sc.nextLine();
		System.out.print("Enter new book price: ");
		double price=sc.nextDouble();
		try(Connection conn = DBConnection.getConnection()){
			String sql="UPDATE Books SET title=?,author=?,price=? WHERE id = ?";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setString(1, title);
			ps.setString(2, author);
			ps.setDouble(3, price);
			ps.setInt(4, id);
			int rows=ps.executeUpdate();
			
			System.out.println(rows>0?"Book updated successfullly":"Book not found");
			
		}
		catch(SQLException e) {
			System.out.println("Error: "+e.getMessage());
			
		}
		
		
	}
	private static void delete() {
		System.out.println("Enter Book Id to delete: ");
		int id=sc.nextInt();
		try(Connection conn = DBConnection.getConnection()){
			String sql="DELETE FROM BOOKS WHERE id=?";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setInt(1, id);
			int rows=ps.executeUpdate();
			
			System.out.println(rows>0?"Book deleted successfullly":"Book not found");
			
		}
		catch(SQLException e) {
			System.out.println("Error: "+e.getMessage());
			
		}
	}

}
