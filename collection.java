package ind7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
class Employee {

	 int id;
	 String ename;
	 double salary;

	
	public Employee(int id, String ename, double salary) {
		super();
		this.id = id;
		this.ename = ename;
		this.salary = salary;
	}
	
	public void disp() {
		System.out.println("Employee Id:"+id);
		System.out.println("Employee Name:"+ename);
	    System.out.println("Employee Salary:"+salary);
	
	}
}
public class ArraylistMenu {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		ArrayList<Employee>emp=new ArrayList<Employee>();

		int ch;
		
		do {
			System.out.println("-----Employee Management System------");
			System.out.println("Press 1.Add Employee");
			System.out.println("Press 2 Read/Display Employee Details");
			System.out.println("Press 3: Search Employee");
			System.out.println("Press 4. Delete Employee");
			System.out.println("Press 5.Exit");
			System.out.println("Enter choice:");
			ch=sc.nextInt();
			switch(ch) {
			case 1: System.out.println("Enter Employee Id:");
			int eId=sc.nextInt();
			System.out.println("Enter Employee Name:");
			String  eName=sc.next();
			System.out.println("Enter Employee Salary:");
			double eSalary=sc.nextDouble();
			Employee e=new Employee(eId,eName,eSalary);
			emp.add(e);
			System.out.println("Emp Data added successfully");
		break;
			case 2:
				if(emp.isEmpty()) {
					System.out.println("Data is Not available(:(:(:");
				}
				else {
					for(Employee ee:emp) {
						ee.disp();
					}
				}
			break;
			
			case 3:
				System.out.println("Enter Which Employee id u want to search:");
			
				int searchEId=sc.nextInt();
				
				boolean found=false;
				
				for(Employee ee:emp) {
					
			
					if(ee.id==searchEId) {
						ee.disp();
						found=true;
						break;
					}
				}
					if(!found) {
						System.out.println("Searching Id not available:");
					}
				
					break;
					case 4:
						System.out.println("Enter which emp Id u want delete:");
						int deid=sc.nextInt();
						Iterator<Employee>itr=emp.iterator();
						boolean deletedId=false;
				        while(itr.hasNext()) {
				        	
				        	Employee e1=itr.next();
				        	
				        	if(e1.id ==deid) {
				        		itr.remove();
				        		deletedId=true;
				        		break;
				        	}
				        	if(!deletedId) {
				        		System.out.println("Employee Id nOt found:");
				        		
				        	}
				        }
				        	
				        	
				        	case 5:
				        		System.out.println("Exit....");
				        	break;
				        	
				        	default:
				        		System.out.println("Bye Bye");
					      
					
					}
				
			
		}while(ch!=5);
		
	}

}
