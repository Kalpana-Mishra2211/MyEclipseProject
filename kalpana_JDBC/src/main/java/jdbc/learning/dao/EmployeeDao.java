package jdbc.learning.dao;

import jdbc_learning.entity.Employee;

public interface EmployeeDao {
	
public void saveEmployee(Employee e);

public void saveEmployeeByPre(Employee e);

public void batchSave();

public void updateEmployee(Employee e);

public void deleteEmployee(int id);

public void getAllEmployee();

public void getEmployeeByName(String name);

public void createTable();


}
