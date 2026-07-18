package com.payroll;
import java.sql.*;
import java.util.Scanner;

public class LeaveManagementSystem
{
    static final String URL ="jdbc:mysql://localhost:3306/leave_management";
    static final String USER = "root";
    static final String PASSWORD = "root";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args)
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =DriverManager.getConnection(URL, USER, PASSWORD);

            createTables(con);

            mainMenu(con);

            con.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public static void createTables(Connection con)
    {
        try
        {
            Statement st =
                    con.createStatement();

            String employeeTable ="CREATE TABLE IF NOT EXISTS employees("+ "emp_id VARCHAR(20) PRIMARY KEY,"+ "emp_name VARCHAR(100) NOT NULL,"
                    + "email VARCHAR(100) UNIQUE NOT NULL,"+ "phone VARCHAR(15) UNIQUE NOT NULL,"+ "department VARCHAR(50) NOT NULL,"
                    + "designation VARCHAR(50) NOT NULL,"+ "joining_date DATE NOT NULL,"+ "status VARCHAR(20) DEFAULT 'ACTIVE'"+ ")";

            st.executeUpdate(employeeTable);


            String leaveRequestTable ="CREATE TABLE IF NOT EXISTS leave_requests("+ "leave_request_id INT PRIMARY KEY "+ "AUTO_INCREMENT,"+ "emp_id VARCHAR(20) NOT NULL,"
                    + "leave_type VARCHAR(30) NOT NULL,"+ "from_date DATE NOT NULL,"+ "to_date DATE NOT NULL,"+ "total_days INT NOT NULL,"
                    + "reason VARCHAR(255),"+ "request_date DATE NOT NULL,"+ "leave_status VARCHAR(20) "
                    + "DEFAULT 'PENDING',"+ "approved_by VARCHAR(100),"+ "approval_date DATE," + "rejection_reason VARCHAR(255),"
                    + ""+ "FOREIGN KEY(emp_id) "+ "REFERENCES employees(emp_id)"+ ")";

            st.executeUpdate(leaveRequestTable);


            String balanceTable ="CREATE TABLE IF NOT EXISTS leave_balance("+ "balance_id INT PRIMARY KEY "+ "AUTO_INCREMENT,"
                    + "emp_id VARCHAR(20) UNIQUE NOT NULL,"+ "casual_leave INT DEFAULT 12,"+ "sick_leave INT DEFAULT 10,"
                    + "earned_leave INT DEFAULT 15,"+ "FOREIGN KEY(emp_id) "+ "REFERENCES employees(emp_id)"+ ")";

            st.executeUpdate(balanceTable);

            System.out.println("Tables Created Successfully");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }



    public static void mainMenu(Connection con)
    {
        int choice;

        do
        {
            System.out.println("\n==============================");

            System.out.println("   LEAVE MANAGEMENT SYSTEM");

            System.out.println("==============================");

            System.out.println("1. Employee Management");

            System.out.println("2. Leave Management");

            System.out.println("3. Leave Approval");

            System.out.println("4. Leave Balance");

            System.out.println("5. Leave Analysis");

            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch(choice)
            {
                case 1:int choice1;

                    do
                    {
                        System.out.println("\n===== EMPLOYEE MANAGEMENT =====");

                        System.out.println("1. Register Employee");

                        System.out.println("2. Update Employee");

                        System.out.println("3. Delete Employee");

                        System.out.println("4. View Employee");

                        System.out.println("5. View All Employees");

                        System.out.println("6. Search Employee");

                        System.out.println("7. Back");

                        System.out.print("Enter Choice: ");

                        choice1 = sc.nextInt();

                        switch(choice1)
                        {
                            case 1:
                                registerEmployee(con);
                                break;

                            case 2:
                                updateEmployee(con);
                                break;

                            case 3:
                                deleteEmployee(con);
                                break;

                            case 4:
                                viewEmployee(con);
                                break;

                            case 5:
                                viewAllEmployees(con);
                                break;

                            case 6:
                                searchEmployee(con);
                                break;

                            case 7:
                                break;

                            default:
                                System.out.println("Invalid Choice");
                        }
                    }
                    while(choice1 != 7);
                    break;

                case 2:int choice2;

                    do
                    {
                        System.out.println("\n===== LEAVE MANAGEMENT =====");

                        System.out.println("1. Apply Leave");

                        System.out.println("2. View Leave Requests");

                        System.out.println("3. Cancel Leave");

                        System.out.println("4. Back");

                        System.out.print("Enter Choice: ");

                        choice2 = sc.nextInt();

                        switch(choice2)
                        {
                            case 1:
                                applyLeave(con);
                                break;

                            case 2:
                                viewLeaveRequests(con);
                                break;

                            case 3:
                                cancelLeave(con);
                                break;

                            case 4:
                                break;

                            default:
                                System.out.println("Invalid Choice");
                        }
                    }
                    while(choice2 != 4);
                    break;

                case 3:
                	int choice3;

                    do
                    {
                        System.out.println("\n===== LEAVE APPROVAL =====");

                        System.out.println("1. View Pending Requests");

                        System.out.println("2. Approve Leave");

                        System.out.println("3. Reject Leave");

                        System.out.println("4. View Leave History");

                        System.out.println("5. Back");

                        System.out.print("Enter Choice: ");

                        choice3 = sc.nextInt();

                        switch(choice3)
                        {
                            case 1:
                                viewPendingLeaves(con);
                                break;

                            case 2:
                                approveLeave(con);
                                break;

                            case 3:
                                rejectLeave(con);
                                break;

                            case 4:
                                viewLeaveHistory(con);
                                break;

                            case 5:
                                break;

                            default:
                                System.out.println("Invalid Choice");
                        }
                    }
                    while(choice3 != 5);
                    break;

                case 4:
                  
                	int choice5;

                    do
                    {
                        System.out.println("\n===== LEAVE BALANCE =====");

                        System.out.println("1. View Leave Balance");

                        System.out.println( "2. Low Leave Balance Employees");

                        System.out.println("3. Back");

                        System.out.print("Enter Choice: ");

                        choice5 = sc.nextInt();

                        switch(choice5)
                        {
                            case 1:
                                viewBalance(con);
                                break;

                            case 2:
                                lowBalanceEmployees(con);
                                break;

                            case 3:
                                break;

                            default:
                                System.out.println("Invalid Choice");
                        }
                    }
                    while(choice5 != 3);

                case 5:
                	int choice6;

                    do
                    {
                        System.out.println("\n===== LEAVE ANALYSIS =====");

                        System.out.println(
                                "1. Employee Leave History");

                        System.out.println("2. Department Leave History");

                        System.out.println("3. Monthly Leave History");

                        

                        System.out.println("4. Back");

                        System.out.print("Enter Choice: ");

                        choice6 = sc.nextInt();

                        switch(choice6)
                        {
                            case 1:
                                employeeLeaveHistory(con);
                                break;

                            case 2:
                                departmentLeaveSummary(con);
                                break;

                            case 3:
                                monthlyLeaveSummary(con);
                                break;

                            case 4:
                                break;

                            default:
                                System.out.println(
                                        "Invalid Choice");
                        }
                    }
                    while(choice6 != 4);
                    break;

                case 6:
                    System.out.println( "Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
        while(choice != 6);
    }

     
    

    

    public static void registerEmployee(Connection con)
    {
        try
        {
            System.out.print("Enter Employee ID: ");

            String empId = sc.next();

            sc.nextLine();

            System.out.print("Enter Employee Name: ");

            String name = sc.nextLine();

            System.out.print("Enter Email: ");

            String email = sc.next();

            System.out.print("Enter Phone: ");

            String phone = sc.next();

            System.out.print("Enter Department: ");

            String department = sc.next();

            System.out.print("Enter Designation: ");

            String designation = sc.next();

            System.out.print("Enter Joining Date "+ "(YYYY-MM-DD): ");

            String joiningDate = sc.next();

            con.setAutoCommit(false);

            String employeeQuery ="INSERT INTO employees("+ "emp_id, emp_name, email, phone,"+ "department, designation, joining_date)"+ " VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps =con.prepareStatement( employeeQuery);

            ps.setString(1, empId);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, department);
            ps.setString(6, designation);

            ps.setDate( 7,Date.valueOf(joiningDate));

            ps.executeUpdate();


            String balanceQuery ="INSERT INTO leave_balance(emp_id)"+ " VALUES(?)";

            PreparedStatement ps2 =con.prepareStatement(balanceQuery);

            ps2.setString(1, empId);

            ps2.executeUpdate();

            con.commit();

            con.setAutoCommit(true);

            System.out.println("Employee Registered Successfully");
        }
        catch(Exception e)
        {
            try
            {
                con.rollback();

                con.setAutoCommit(true);
            }
            catch(Exception ex)
            {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
    }


    public static void updateEmployee(Connection con)
    {
        try
        {
            System.out.print("Enter Employee ID: ");

            String empId = sc.next();

            System.out.print("Enter New Department: ");

            String department = sc.next();

            System.out.print("Enter New Designation: ");

            String designation = sc.next();

            String query ="UPDATE employees "+ "SET department=?, "+ "designation=? "+ "WHERE emp_id=?";

            PreparedStatement ps =con.prepareStatement(query);

            ps.setString(1, department);
            ps.setString(2, designation);
            ps.setString(3, empId);

            int result =ps.executeUpdate();

            if(result > 0)
            {
                System.out.println("Employee Updated Successfully");
            }
            else
            {
                System.out.println("Employee Not Found");
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }


    public static void deleteEmployee(Connection con)
    {
        try
        {
            System.out.print("Enter Employee ID: ");

            String empId = sc.next();

            con.setAutoCommit(false);


            String deleteBalance ="DELETE FROM leave_balance "+ "WHERE emp_id=?";

            PreparedStatement ps1 =con.prepareStatement(deleteBalance);

            ps1.setString(1, empId);

            ps1.executeUpdate();


            String deleteRequests ="DELETE FROM leave_requests "+ "WHERE emp_id=?";

            PreparedStatement ps2 =con.prepareStatement(deleteRequests);

            ps2.setString(1, empId);

            ps2.executeUpdate();


            String deleteEmployee ="DELETE FROM employees "+ "WHERE emp_id=?";

            PreparedStatement ps3 = con.prepareStatement(deleteEmployee);

            ps3.setString(1, empId);

            int result =ps3.executeUpdate();

            if(result > 0)
            {
                con.commit();

                System.out.println("Employee Deleted Successfully");
            }
            else
            {
                con.rollback();

                System.out.println("Employee Not Found");
            }

            con.setAutoCommit(true);
        }
        catch(Exception e)
        {
            try
            {
                con.rollback();

                con.setAutoCommit(true);
            }
            catch(Exception ex)
            {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
    }

    

    public static void viewEmployee(Connection con)
    {
        try
        {
            System.out.print("Enter Employee ID: ");

            String empId = sc.next();

            String query ="SELECT * FROM employees "+ "WHERE emp_id=?";

            PreparedStatement ps =con.prepareStatement(query);

            ps.setString(1, empId);

            ResultSet rs =ps.executeQuery();

            if(rs.next())
            {
                System.out.println("\nEmployee ID: "+ rs.getString("emp_id"));

                System.out.println("Name: "+ rs.getString("emp_name"));

                System.out.println("Email: "+ rs.getString("email"));

                System.out.println("Phone: "+ rs.getString("phone"));

                System.out.println("Department: "+ rs.getString("department"));

                System.out.println("Designation: "+ rs.getString("designation"));

                System.out.println("Joining Date: "+ rs.getDate("joining_date"));

                System.out.println("Status: "+ rs.getString("status"));
            }
            else
            {
                System.out.println("Employee Not Found");
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

   

    public static void viewAllEmployees(Connection con)
    {
        try
        {
            String query =
                    "SELECT * FROM employees";

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(query);

            while(rs.next())
            {
                System.out.println( rs.getString("emp_id") + " | " + rs.getString("emp_name") + " | " + rs.getString("department") + " | " + rs.getString("designation")
                        + " | "+ rs.getString("status"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

   

    public static void searchEmployee(Connection con)
    {
        try
        {
            sc.nextLine();

            System.out.print("Enter Name or Department: ");

            String search = sc.nextLine();

            String query ="SELECT * FROM employees "+ "WHERE emp_name LIKE ? "+ "OR department LIKE ?";

            PreparedStatement ps =con.prepareStatement(query);

            ps.setString( 1,"%" + search + "%");

            ps.setString( 2, "%" + search + "%");

            ResultSet rs = ps.executeQuery();

            while(rs.next())
            {
                System.out.println(rs.getString("emp_id")+ " | "+ rs.getString("emp_name")+ " | "+ rs.getString("department"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    

    public static void applyLeave(Connection con)
    {
        try
        {
            System.out.print("Enter Employee ID: ");

            String empId = sc.next();

            if(!employeeExists(con, empId))
            {
                System.out.println( "Employee Not Found");

                return;
            }

            System.out.print("Enter Leave Type "+ "(CASUAL/SICK/EARNED): ");

            String type = sc.next();

            if(!validLeaveType(type))
            {
                System.out.println("Invalid Leave Type");

                return;
            }

            System.out.print("Enter From Date "+ "(YYYY-MM-DD): ");

            Date from = Date.valueOf(sc.next());

            System.out.print( "Enter To Date " + "(YYYY-MM-DD): ");

            Date to = Date.valueOf(sc.next());

            if(to.before(from))
            {
                System.out.println("Invalid Date Range");

                return;
            }

            int totalDays =(int)((to.getTime()- from.getTime())/(1000 * 60 * 60 * 24))+ 1;

            sc.nextLine();

            System.out.print("Enter Reason: ");

            String reason =sc.nextLine();

            String query ="INSERT INTO leave_requests("+ "emp_id, leave_type, from_date,"+ "to_date, total_days, reason,"+ "request_date)"
                    + " VALUES(?,?,?,?,?,?,CURDATE())";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, empId);

            ps.setString(2,type.toUpperCase());

            ps.setDate(3, from);

            ps.setDate(4, to);

            ps.setInt(5, totalDays);

            ps.setString(6, reason);

            ps.executeUpdate();

            System.out.println("Leave Applied Successfully");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

   
    public static void viewLeaveRequests(
            Connection con)
    {
        try
        {
            System.out.print("Enter Employee ID: ");

            String empId = sc.next();

            String query = "SELECT * FROM leave_requests " + "WHERE emp_id=? " + "ORDER BY request_date DESC";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, empId);

            ResultSet rs =ps.executeQuery();

            while(rs.next())
            {
                System.out.println("\nRequest ID: "+ rs.getInt( "leave_request_id"));

                System.out.println("Leave Type: "+ rs.getString("leave_type"));

                System.out.println("From Date: "+ rs.getDate("from_date"));

                System.out.println("To Date: "+ rs.getDate("to_date"));

                System.out.println("Total Days: " + rs.getInt("total_days"));

                System.out.println("Reason: "+ rs.getString("reason"));

                System.out.println("Status: "+ rs.getString(  "leave_status"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    

    public static void cancelLeave(Connection con)
    {
        try
        {
            System.out.print("Enter Leave Request ID: ");

            int requestId =sc.nextInt();

            String query =     "DELETE FROM leave_requests "+ "WHERE leave_request_id=? "+ "AND leave_status='PENDING'";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, requestId);

            int result = ps.executeUpdate();

            if(result > 0)
            {
                System.out.println("Leave Cancelled Successfully");
            }
            else
            {
                System.out.println("Only Pending Leave " + "Can Be Cancelled");
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    

    public static void approvalMenu(Connection con)
    {
        int choice;

        do
        {
            System.out.println("\n===== LEAVE APPROVAL =====");

            System.out.println("1. View Pending Requests");

            System.out.println("2. Approve Leave");

            System.out.println("3. Reject Leave");

            System.out.println("4. View Leave History");

            System.out.println("5. Back");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    viewPendingLeaves(con);
                    break;

                case 2:
                    approveLeave(con);
                    break;

                case 3:
                    rejectLeave(con);
                    break;

                case 4:
                    viewLeaveHistory(con);
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
        while(choice != 5);
    }

    
    public static void viewPendingLeaves(
            Connection con)
    {
        try
        {
            String query =
                    "SELECT lr.leave_request_id,"
                    + "e.emp_id,"
                    + "e.emp_name,"
                    + "e.department,"
                    + "lr.leave_type,"
                    + "lr.from_date,"
                    + "lr.to_date,"
                    + "lr.total_days,"
                    + "lr.reason "
                    + "FROM employees e "
                    + "JOIN leave_requests lr "
                    + "ON e.emp_id=lr.emp_id "
                    + "WHERE lr.leave_status="
                    + "'PENDING'";

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(query);

            while(rs.next())
            {
                System.out.println(
                        "\nRequest ID: "
                        + rs.getInt(
                                "leave_request_id"));

                System.out.println(
                        "Employee ID: "
                        + rs.getString(
                                "emp_id"));

                System.out.println(
                        "Employee Name: "
                        + rs.getString(
                                "emp_name"));

                System.out.println(
                        "Department: "
                        + rs.getString(
                                "department"));

                System.out.println(
                        "Leave Type: "
                        + rs.getString(
                                "leave_type"));

                System.out.println(
                        "From: "
                        + rs.getDate(
                                "from_date"));

                System.out.println(
                        "To: "
                        + rs.getDate(
                                "to_date"));

                System.out.println(
                        "Total Days: "
                        + rs.getInt(
                                "total_days"));

                System.out.println(
                        "Reason: "
                        + rs.getString(
                                "reason"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

   

    public static void approveLeave(Connection con)
    {
        try
        {
            System.out.print(
                    "Enter Leave Request ID: ");

            int requestId =
                    sc.nextInt();

            con.setAutoCommit(false);

            String query =
                    "SELECT emp_id,"
                    + "leave_type,"
                    + "total_days "
                    + "FROM leave_requests "
                    + "WHERE leave_request_id=? "
                    + "AND leave_status='PENDING'";

            PreparedStatement ps1 =
                    con.prepareStatement(query);

            ps1.setInt(1, requestId);

            ResultSet rs =
                    ps1.executeQuery();

            if(!rs.next())
            {
                System.out.println(
                        "Invalid Leave Request");

                con.rollback();

                con.setAutoCommit(true);

                return;
            }

            String empId =
                    rs.getString("emp_id");

            String type =
                    rs.getString("leave_type");

            int days =
                    rs.getInt("total_days");

            String column =
                    getBalanceColumn(type);


            String balanceQuery =
                    "SELECT " + column
                    + " FROM leave_balance "
                    + "WHERE emp_id=?";

            PreparedStatement ps2 =
                    con.prepareStatement(
                            balanceQuery);

            ps2.setString(1, empId);

            ResultSet balance =
                    ps2.executeQuery();

            balance.next();

            int available =
                    balance.getInt(column);

            if(available < days)
            {
                System.out.println(
                        "Insufficient Leave Balance");

                con.rollback();

                con.setAutoCommit(true);

                return;
            }

            sc.nextLine();

            System.out.print(
                    "Enter Approver Name: ");

            String approver =
                    sc.nextLine();


            String updateRequest =
                    "UPDATE leave_requests "
                    + "SET leave_status='APPROVED',"
                    + "approved_by=?,"
                    + "approval_date=CURDATE() "
                    + "WHERE leave_request_id=?";

            PreparedStatement ps3 =
                    con.prepareStatement(
                            updateRequest);

            ps3.setString(1, approver);

            ps3.setInt(2, requestId);

            ps3.executeUpdate();


            String updateBalance =
                    "UPDATE leave_balance "
                    + "SET " + column
                    + " = " + column
                    + " - ? "
                    + "WHERE emp_id=?";

            PreparedStatement ps4 =
                    con.prepareStatement(
                            updateBalance);

            ps4.setInt(1, days);

            ps4.setString(2, empId);

            ps4.executeUpdate();

            con.commit();

            con.setAutoCommit(true);

            System.out.println(
                    "Leave Approved Successfully");
        }
        catch(Exception e)
        {
            try
            {
                con.rollback();

                con.setAutoCommit(true);
            }
            catch(Exception ex)
            {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }
    }

    

    public static void rejectLeave(Connection con)
    {
        try
        {
            System.out.print(
                    "Enter Leave Request ID: ");

            int requestId =
                    sc.nextInt();

            sc.nextLine();

            System.out.print(
                    "Enter Rejection Reason: ");

            String reason =
                    sc.nextLine();

            String query =
                    "UPDATE leave_requests "
                    + "SET leave_status='REJECTED',"
                    + "rejection_reason=?,"
                    + "approval_date=CURDATE() "
                    + "WHERE leave_request_id=? "
                    + "AND leave_status='PENDING'";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, reason);

            ps.setInt(2, requestId);

            int result =
                    ps.executeUpdate();

            if(result > 0)
            {
                System.out.println(
                        "Leave Rejected Successfully");
            }
            else
            {
                System.out.println(
                        "Invalid Leave Request");
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

   

    public static void viewLeaveHistory(
            Connection con)
    {
        try
        {
            System.out.print(
                    "Enter Employee ID: ");

            String empId = sc.next();

            String query =
                    "SELECT * FROM leave_requests "
                    + "WHERE emp_id=? "
                    + "AND leave_status IN "
                    + "('APPROVED','REJECTED') "
                    + "ORDER BY approval_date DESC";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, empId);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next())
            {
                System.out.println(
                        "\nRequest ID: "
                        + rs.getInt(
                                "leave_request_id"));

                System.out.println(
                        "Leave Type: "
                        + rs.getString(
                                "leave_type"));

                System.out.println(
                        "Total Days: "
                        + rs.getInt(
                                "total_days"));

                System.out.println(
                        "Status: "
                        + rs.getString(
                                "leave_status"));

                System.out.println(
                        "Approved By: "
                        + rs.getString(
                                "approved_by"));

                System.out.println(
                        "Approval Date: "
                        + rs.getDate(
                                "approval_date"));

                System.out.println(
                        "Rejection Reason: "
                        + rs.getString(
                                "rejection_reason"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    

    public static void viewBalance(Connection con)
    {
        try
        {
            System.out.print(
                    "Enter Employee ID: ");

            String empId = sc.next();

            String query =
                    "SELECT e.emp_id,"
                    + "e.emp_name,"
                    + "lb.casual_leave,"
                    + "lb.sick_leave,"
                    + "lb.earned_leave "
                    + "FROM employees e "
                    + "JOIN leave_balance lb "
                    + "ON e.emp_id=lb.emp_id "
                    + "WHERE e.emp_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, empId);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next())
            {
                System.out.println(
                        "Employee ID: "
                        + rs.getString(
                                "emp_id"));

                System.out.println(
                        "Employee Name: "
                        + rs.getString(
                                "emp_name"));

                System.out.println(
                        "Casual Leave: "
                        + rs.getInt(
                                "casual_leave"));

                System.out.println(
                        "Sick Leave: "
                        + rs.getInt(
                                "sick_leave"));

                System.out.println(
                        "Earned Leave: "
                        + rs.getInt(
                                "earned_leave"));
            }
            else
            {
                System.out.println(
                        "Employee Not Found");
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public static void lowBalanceEmployees(
            Connection con)
    {
        try
        {
            String query =
                    "SELECT e.emp_id,"
                    + "e.emp_name,"
                    + "lb.casual_leave,"
                    + "lb.sick_leave,"
                    + "lb.earned_leave "
                    + "FROM employees e "
                    + "JOIN leave_balance lb "
                    + "ON e.emp_id=lb.emp_id "
                    + "WHERE lb.casual_leave <= 3 "
                    + "OR lb.sick_leave <= 3 "
                    + "OR lb.earned_leave <= 3";

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(query);

            boolean found = false;

            while(rs.next())
            {
                found = true;

                System.out.println(
                        "\nEmployee ID: "
                        + rs.getString("emp_id"));

                System.out.println(
                        "Employee Name: "
                        + rs.getString("emp_name"));

                System.out.println(
                        "Casual Leave: "
                        + rs.getInt("casual_leave"));

                System.out.println(
                        "Sick Leave: "
                        + rs.getInt("sick_leave"));

                System.out.println(
                        "Earned Leave: "
                        + rs.getInt("earned_leave"));

                System.out.println("--------------------------");
            }

            if(!found)
            {
                System.out.println(
                        "No Employees Have Low Leave Balance");
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

   
   

    public static void employeeLeaveHistory(
            Connection con)
    {
        try
        {
            System.out.print(
                    "Enter Employee ID: ");

            String empId = sc.next();

            String query =
                    "SELECT e.emp_id,"
                    + "e.emp_name,"
                    + "lr.leave_type,"
                    + "lr.from_date,"
                    + "lr.to_date,"
                    + "lr.total_days,"
                    + "lr.leave_status "
                    + "FROM employees e "
                    + "JOIN leave_requests lr "
                    + "ON e.emp_id=lr.emp_id "
                    + "WHERE e.emp_id=? "
                    + "ORDER BY lr.request_date DESC";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, empId);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next())
            {
                System.out.println( rs.getString("emp_id")+ " | "  + rs.getString(  "emp_name")+ " | "  + rs.getString(  "leave_type")+ " | "
                        + rs.getDate( "from_date")+ " | "
                        + rs.getDate("to_date")+ " | "
                        + rs.getInt( "total_days")+ " Days | "+ rs.getString( "leave_status"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    

    public static void departmentLeaveSummary(
            Connection con)
    {
        try
        {
            String query =
                    "SELECT e.department,"
                    + "COUNT(lr.leave_request_id) "
                    + "AS total_requests,"
                    + "SUM(lr.total_days) "
                    + "AS total_leave_days "
                    + "FROM employees e "
                    + "JOIN leave_requests lr "
                    + "ON e.emp_id=lr.emp_id "
                    + "WHERE lr.leave_status="
                    + "'APPROVED' "
                    + "GROUP BY e.department "
                    + "ORDER BY total_leave_days DESC";

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(query);

            while(rs.next())
            {
                System.out.println(
                        "Department: "
                        + rs.getString(
                                "department"));

                System.out.println(
                        "Total Requests: "
                        + rs.getInt(
                                "total_requests"));

                System.out.println(
                        "Total Leave Days: "
                        + rs.getInt(
                                "total_leave_days"));

                System.out.println();
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

   
    public static void monthlyLeaveSummary(
            Connection con)
    {
        try
        {
            String query =
                    "SELECT MONTHNAME(from_date) "
                    + "AS month_name,"
                    + "COUNT(*) AS total_requests,"
                    + "SUM(total_days) "
                    + "AS total_days "
                    + "FROM leave_requests "
                    + "WHERE leave_status='APPROVED' "
                    + "GROUP BY MONTH(from_date),"
                    + "MONTHNAME(from_date) "
                    + "ORDER BY MONTH(from_date)";

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(query);

            while(rs.next())
            {
                System.out.println(
                        rs.getString(
                                "month_name")
                        + " | Requests: "
                        + rs.getInt(
                                "total_requests")
                        + " | Leave Days: "
                        + rs.getInt(
                                "total_days"));
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    
   

    public static boolean employeeExists(
            Connection con,
            String empId)
    {
        try
        {
            String query =
                    "SELECT emp_id "
                    + "FROM employees "
                    + "WHERE emp_id=? "
                    + "AND status='ACTIVE'";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, empId);

            ResultSet rs =
                    ps.executeQuery();

            return rs.next();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        return false;
    }

   

    public static boolean validLeaveType(
            String type)
    {
        return type.equalsIgnoreCase("CASUAL")||type.equalsIgnoreCase( "SICK")|| type.equalsIgnoreCase("EARNED");
    }

    

    public static String getBalanceColumn(
            String type)
    {
        if(type.equalsIgnoreCase("CASUAL"))
        {
            return "casual_leave";
        }

        if(type.equalsIgnoreCase(  "SICK"))
        {
            return "sick_leave";
        }

        return "earned_leave";
    }
}