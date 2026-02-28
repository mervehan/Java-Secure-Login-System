import java.sql.*;
import java.sql.SQLException;
import java.security.MessageDigest;
import java.util.Scanner;

public class DatabaseManager {

	private static final String URL = "jdbc:sqlite:java_secure_login_system.db";
	private static Connection con;
	
	public static void startConnection() {
	
	try {
	con=DriverManager.getConnection(URL);
    System.out.println("Connection successful");
	}catch(Exception e) {
	System.out.println("Connection error:" + e.getMessage());
	}
	
}
	public static void createTable() {
	
		 String sql="CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY, username TEXT, password_hash TEXT)";
		try{
		 Statement st=con.createStatement();
		 st.execute(sql);
		 System.out.println("The table has been created successfully.");
		
		}catch (Exception e) {
	        System.out.println("Table creation error:" + e.getMessage());
		
	}
}
	
	public static void addUser(String username,String password) {
		
	String sql2="INSERT INTO users(username, password_hash) VALUES(?, ?)";
	try {
	
	PreparedStatement pst=con.prepareStatement(sql2);
	pst.setString(1, username);
	pst.setString(2, password);
	pst.executeUpdate();
	System.out.println("User registered successfully:");
	
	}catch (Exception e) {
        System.out.println("Error adding user: " + e.getMessage());
	
	}
}
	
	public static String hashPassword(String password) {
		
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] hash = md.digest(password.getBytes());
			
			StringBuilder hexString = new StringBuilder();
	        
	        for (byte b : hash) {
	            String hex = Integer.toHexString(0xff & b);
	            if (hex.length() == 1) hexString.append('0');
	            hexString.append(hex);
	        }
	        return hexString.toString(); 
	    } catch (Exception e) {
	        throw new RuntimeException(e);
	    }
	}
	
	
	public static void displayUsers() {
	   
	    String sql = "SELECT id, username, password_hash FROM users";
	    
	    try {
	        Statement st = con.createStatement();
	        ResultSet rs = st.executeQuery(sql); 
	        
	        System.out.println("\n--- Registered User List ---");
	        
	        
	        while (rs.next()) {
	            int id = rs.getInt("id");
	            String name = rs.getString("username");
	            String pass = rs.getString("password_hash");
	            
	            System.out.println("ID: " + id + " | Username: " + name + " | Password Hash: " + pass);
	        }
	       
	        st.close();
	        
	    } catch (Exception e) {
	        System.err.println("Data retrieval error: " + e.getMessage());
	    }
	}
		
	public static boolean loginUser(String username, String password) {
	 
	    String enteredHash = hashPassword(password);
	    String sql4 = "SELECT * FROM users WHERE username = ? AND password_hash = ?";
	    
	    try {
	        PreparedStatement pstmt = con.prepareStatement(sql4);
	        pstmt.setString(1, username);
	        pstmt.setString(2, enteredHash);
	        
	        ResultSet rs = pstmt.executeQuery();
	        
	        
	        if (rs.next()) {
	            System.out.println("Login Successful! Welcome, " + username);
	            return true;
	        } else {
	            System.out.println("Login Failed: Invalid username or password.");
	            return false;
	        }
	        
	    } catch (Exception e) {
	        System.err.println("Login error: " + e.getMessage());
	        return false;
	    }
	}
	
	
	public static boolean loginControl() { 
	    int counter = 5;
	    String userName = ""; 
	    String password = ""; 
	    Scanner scan = new Scanner(System.in);

	    do {
	        System.out.println("\n--- Login Panel (Attempts Left: " + counter + ") ---");
	        System.out.print("Enter Username: ");
	        userName = scan.nextLine();
	        
	        System.out.print("Enter Password: ");
	        password = scan.nextLine();

	        
	        if (loginUser(userName, password)) { 
	           
	            return true; 
	        } else {
	            counter--;
	            if (counter > 0) {
	                System.out.println("Invalid username or password! ");
	            
	            }
	        }

	    } while (counter > 0);

	    System.out.println("All attempts exhausted. Access Denied!");
	    return false;
	}
	
	public static void main(String[] args) {
	    startConnection();
	    createTable();
	    
	    Scanner mainScan = new Scanner(System.in);
	    System.out.println("--- WELCOME TO SIBER SYSTEM ---");
	    System.out.println("1. Register (New User)");
	    System.out.println("2. Login (Existing User)");
	    System.out.print("Please select an option: ");
	    
	    int choice = mainScan.nextInt();
	    mainScan.nextLine(); 
	    if (choice == 1) {
	        
	        System.out.print("Create a Username: ");
	        String newNetUser = mainScan.nextLine();
	        System.out.print("Create a Password: ");
	        String newPass = mainScan.nextLine();
	        
	       
	        addUser(newNetUser, hashPassword(newPass));
	        System.out.println("Registration complete! Now you can login.");
	        
	        
	        loginControl(); 

	    } else if (choice == 2) {
	        
	        if (loginControl()) {
	            System.out.println("\nSUCCESS: Access Granted!");
	            displayUsers(); 
	        } else {
	            System.out.println("\nFAILURE: Access Denied!");
	        }
	    } else {
	        System.out.println("Invalid selection. System restarting...");
	    }
	}

}
