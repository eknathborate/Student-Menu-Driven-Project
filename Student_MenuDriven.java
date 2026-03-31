package studentData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Student_MenuDriven {
	    public static void main(String[] args) {
	        String url = "jdbc:mysql://localhost:3306/student";
	        String user = "root";
	        String pass = "Eknath@123";
	        Scanner sc = new Scanner(System.in);

	        try {
	            Connection connection = DriverManager.getConnection(url, user, pass);
	            Statement statement = connection.createStatement();

	            while (true) {
	                System.out.println("\n------------------ STUDENT MANAGEMENT SYSTEM ------------------");
	                System.out.println("1. Show Student List");
	                System.out.println("2. Add Student");
	                System.out.println("3. Delete Student");
	                System.out.println("4. Update Student");
	                System.out.println("5. Exit");
	                System.out.print("Enter your choice: ");
	                int choice = sc.nextInt();

	                if (choice == 1) {
	                    System.out.println("\n--- Student List ---");
	                    ResultSet resultset = statement.executeQuery("SELECT * FROM student");
	                    System.out.println("ID\tName\tAge\tGender\tDepartment\tAddress\tPhone");
	                    while (resultset.next()) {
	                        System.out.println(
	                                resultset.getInt("ID") + "\t" +
	                                resultset.getString("name") + "\t" +
	                                resultset.getInt("age") + "\t" +
	                                resultset.getString("gender") + "\t" +
	                                resultset.getString("department") + "\t" +
	                                resultset.getString("address") + "\t" +
	                                resultset.getString("phone_number"));
	                    }
	                }

	                else if (choice == 2) {
	                    System.out.print("Enter Student ID: ");
	                    int id = sc.nextInt();
	                    sc.nextLine();
	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();
	                    System.out.print("Enter Age: ");
	                    int age = sc.nextInt();
	                    sc.nextLine();
	                    System.out.print("Enter Gender: ");
	                    String gender = sc.nextLine();
	                    System.out.print("Enter Department: ");
	                    String dept = sc.nextLine();
	                    System.out.print("Enter Address: ");
	                    String address = sc.nextLine();
	                    System.out.print("Enter Phone Number: ");
	                    String phone = sc.nextLine();

	                    int addResult = statement.executeUpdate(
	                        "INSERT INTO student VALUES(" + id + ", '" + name + "', " + age + ", '" + gender + "', '" + dept + "', '" + address + "', '" + phone + "')"
	                    );
	                    if (addResult > 0)
	                        System.out.println("Student Added Successfully!");
	                    else
	                        System.out.println("Failed to Add Student.");
	                }
	                else if (choice == 3) {
	                    System.out.print("Enter Student ID to delete: ");
	                    int delId = sc.nextInt();
	                    ResultSet rsDel = statement.executeQuery("SELECT * FROM student WHERE ID = " + delId);
	                    if (rsDel.next()) {
	                        System.out.println("Deleting Student: " + rsDel.getString("name"));
	                        int delResult = statement.executeUpdate("DELETE FROM student WHERE ID = " + delId);
	                        if (delResult > 0)
	                            System.out.println("Student Deleted Successfully!");
	                    } else {
	                        System.out.println("Student ID not found.");
	                    }
	                }

	        
	                else if (choice == 4) {
	                    System.out.print("Enter Student ID to update: ");
	                    int updId = sc.nextInt();
	                    ResultSet resultsetUpdate = statement.executeQuery("SELECT * FROM student WHERE ID = " + updId);

	                    if (resultsetUpdate.next()) {
	                        String nameOld = resultsetUpdate.getString("name");
	                        int ageOld = resultsetUpdate.getInt("age");
	                        String genderOld = resultsetUpdate.getString("gender");
	                        String deptOld = resultsetUpdate.getString("department");
	                        String addrOld = resultsetUpdate.getString("address");
	                        String phoneOld = resultsetUpdate.getString("phone_number");

	                        System.out.println("\nCurrent Data:");
	                        System.out.println("Name: " + nameOld);
	                        System.out.println("Age: " + ageOld);
	                        System.out.println("Gender: " + genderOld);
	                        System.out.println("Department: " + deptOld);
	                        System.out.println("Address: " + addrOld);
	                        System.out.println("Phone: " + phoneOld);

	                        sc.nextLine(); 
	                        String yn;

	                        System.out.print("Update Name? (y/n): ");
	                        yn = sc.nextLine();
	                        if (yn.equalsIgnoreCase("y")) {
	                            System.out.print("Enter New Name: ");
	                            nameOld = sc.nextLine();
	                        }

	                        System.out.print("Update Age? (y/n): ");
	                        yn = sc.nextLine();
	                        if (yn.equalsIgnoreCase("y")) {
	                            System.out.print("Enter New Age: ");
	                            ageOld = sc.nextInt();
	                            sc.nextLine();
	                        }

	                        System.out.print("Update Gender? (y/n): ");
	                        yn = sc.nextLine();
	                        if (yn.equalsIgnoreCase("y")) {
	                            System.out.print("Enter New Gender: ");
	                            genderOld = sc.nextLine();
	                        }

	                        System.out.print("Update Department? (y/n): ");
	                        yn = sc.nextLine();
	                        if (yn.equalsIgnoreCase("y")) {
	                            System.out.print("Enter New Department: ");
	                            deptOld = sc.nextLine();
	                        }

	                        System.out.print("Update Address? (y/n): ");
	                        yn = sc.nextLine();
	                        if (yn.equalsIgnoreCase("y")) {
	                            System.out.print("Enter New Address: ");
	                            addrOld = sc.nextLine();
	                        }

	                        System.out.print("Update Phone Number? (y/n): ");
	                        yn = sc.nextLine();
	                        if (yn.equalsIgnoreCase("y")) {
	                            System.out.print("Enter New Phone Number: ");
	                            phoneOld = sc.nextLine();
	                        }

	                        int updResult = statement.executeUpdate(
	                            "UPDATE student SET name='" + nameOld + "', age=" + ageOld +
	                            ", gender='" + genderOld + "', department='" + deptOld +
	                            "', address='" + addrOld + "', phone_number='" + phoneOld +
	                            "' WHERE ID=" + updId
	                        );

	                        if (updResult > 0)
	                            System.out.println("Student Updated Successfully!");

	                        System.out.println("\nUpdated Data:");
	                        ResultSet resultsetNew = statement.executeQuery("SELECT * FROM student WHERE ID = " + updId);
	                        while (resultsetNew.next()) {
	                            System.out.println("ID: " + resultsetNew.getInt("ID"));
	                            System.out.println("Name: " + resultsetNew.getString("name"));
	                            System.out.println("Age: " + resultsetNew.getInt("age"));
	                            System.out.println("Gender: " + resultsetNew.getString("gender"));
	                            System.out.println("Department: " + resultsetNew.getString("department"));
	                            System.out.println("Address: " + resultsetNew.getString("address"));
	                            System.out.println("Phone: " + resultsetNew.getString("phone_number"));
	                        }
	                    } else {
	                        System.out.println("Student ID not found.");
	                    }
	                }

	                else if (choice == 5) {
	                    System.out.println("Exit Successfully From Student");
	                    connection.close();
	                    sc.close();
	                    System.exit(0);
	                }

	                else {
	                    System.out.println("Invalid choice! Please select between 1–5.");
	                }
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	   }
}