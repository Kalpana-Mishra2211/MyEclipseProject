package jdbc.learning;

import java.sql.SQLException;


import jdbc.learning.dao.EmployeeDao;
import jdbc.learning.dao.EmployeeDaoImpl;
import jdbc_learning.entity.Employee;

	public class Main {
	   public static void main(String[] arr) throws SQLException {
		  Employee e = new Employee(2,"Anu","Female",2454);
		  //e.setName("shubhi");
		  //e.setId(7);
		 
		  EmployeeDao edao = new EmployeeDaoImpl();
		  //edao.saveEmployee(e);
		 // edao.updateEmployee(e);
		//  edao.saveEmployeeByPre(e);
		  //edao.deleteEmployee(5);
		 // edao.batchSave();
		//  edao.createTable();
		  edao.getEmployeeByName("shubhi");
		
		  
		  
		   System.out.println("Done ");
		   
	   }
	}


