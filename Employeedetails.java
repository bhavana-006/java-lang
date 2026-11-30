import java.util.Scanner;
public class employee 
{

  private String employeeName;
  private String gender;
  private String department;
  private int age;
  private String email;
  private String city;
  private String employeeid;
  private String designation;
  private double salary;

  
    public void setemployName(String employName)
 {
        this.employeeName = employName;
    }

    public String getemployName() 
{
        return employeeName;
    }

 public void setGender(String gender) 
{
        this.gender = gender;
    }

    public String getGender() 
{
        return gender;
    }

 public void setDepartment(String department)
 {
        this.department = department;
    }

    public String getDepartment() 
{
        return department;
    }

public void setAge(int age)
 {
        this.age = age;
    }

    public int getage() 
{
        return age;
    }

public void setEmail(String email) 
{
        this.email = email;
    }

    public String getEmail() 
{
        return email;
    }

 public void setCity(String city)
 {
        this.city = city;
    }

    public String getCity()
 {
        return city;
    }


    public void setEmployid(String employid) 
{
        this.employeeid = employeeid;
    }

    public String getEmployid() 
{
        return employeeid;
    }

      
      
    
    public void setDesignation(String designation)
 {
        this.designation = designation;
    }

    public String getDesignation() 
{
        return designation;
    }

    
    public void setSalary(double salary) 
{
        this.salary = salary;
    }

    public double getSalary()
 {
        return salary;
    }

    public static void main(String[] args)
 {


        Scanner sc= new Scanner (System.in);
	employee e = new employee();


        System.out.println("enter employee name:");
        e.setemployName(sc.next());

        System.out.println("enter gender Id:");
        e.setGender(sc.next());

        System.out.println("enter employee department:");
        e.setDepartment(sc.next());

        System.out.println("enter employee Age:");
        e.setage(sc.next());

        System.out.println("enter employee Email:");
        e.setEmail(sc.next());

        System.out.println("enter employee city:");
        e.setCity(sc.next());

        System.out.println("enter employee id:");
        e.setemployid(sc.next());

        System.out.println("enter employee Designation:");
        e.setDesignation(sc.next());

        System.out.println("enter employee salary");
        e.setSalary(sc.nextDouble());

        System.out.println("employee Name:"+e.getemployName());
        System.out.println("employee Gender:"+e.getGender());
        System.out.println("employee Department: " + e.getDepartment());
        System.out.println("employee Age: " + e.getAge());
        System.out.println("employee Email: " + e.getEmail());
        System.out.println("employee City: " + e.getCity());
        System.out.println("employee ID: " + e.getemployid());
        System.out.println("employee Designation: " + e.getDesignation());
        System.out.println("employee Salary: " + e.getSalary());
 }}
       


  