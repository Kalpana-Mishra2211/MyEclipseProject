package jdbc.learning.dao;
import java.sql.*;

import jdbc_learning.entity.Employee;

public class EmployeeDaoImpl implements EmployeeDao{
	
	static Connection conn=null;
	static {
		try {
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "root");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void saveEmployee(Employee e) {
		try {
			Statement statement=conn.createStatement();
			statement.executeUpdate("insert into employee(id,name,gender,salary) values("+e.getId()+",'"+e.getName()+
					"','"+e.getGender()+"',"+e.getSalary()+")");
			
			System.out.println("---------Done--------");
			statement.close();
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}		
	}

	@Override
	public void updateEmployee(Employee e) {
		try {
			Statement statement=conn.createStatement();
			statement.executeUpdate("update employee set name='"+e.getName()+"' where id="+e.getId()+"");
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		
	}

	@Override
	public void deleteEmployee(int id) {
		try {
			Statement statement=conn.createStatement();
			statement.executeUpdate("delete from employee  where id="+id+"");
		} catch (SQLException e) {
		
			e.printStackTrace();
		}
		
	}

	@Override
	public void getAllEmployee() {
		try {
			Statement statement=conn.createStatement();
			ResultSet rs = statement.executeQuery("select * from employee");
			while(rs.next()) {
				System.out.println("Id="+rs.getInt(1)+"\t Name="+rs.getString(2)+"\t Gender="+rs.getString(3)+"\t Salary="+rs.getInt(4));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}		
	}

	@Override
	public void getEmployeeByName(String name) {
		try(PreparedStatement ps =conn.prepareStatement("select * from employee where name=?")) {
			ps.setString(1,name);
			ResultSet rs =ps.executeQuery();
			while (rs.next()) {
				System.out.println(
						"Id="+rs.getInt(1)+"\t Name="+rs.getString(2)+"\t Gender="+rs.getString(3)+"\t Salary="+rs.getInt(4)
						);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void saveEmployeeByPre(Employee e) {
		try (PreparedStatement ps =conn.prepareStatement("insert into employee(id,name,gender,salary) values(?,?,?,?)")){
			conn.setAutoCommit(false);
			ps.setInt(1,e.getId());
			ps.setString(2,e.getName());
			ps.setString(3,e.getGender());
			ps.setInt(4,e.getSalary());
			ps.executeUpdate();		
			conn.commit();
		} catch (SQLException e1) {
			try {
				conn.rollback();
			} catch (SQLException e2) {
				e2.printStackTrace();
			}
			e1.printStackTrace();
		}
		
	}

	@Override
	public void batchSave() {
	try (PreparedStatement ps = conn.prepareStatement("insert into emp2(id,name,gender,salary) values(?,?,?,?)")){
		conn.setAutoCommit(false);
		for(int i=0;i<20;i++) {
			ps.setInt(1,i+3);
			ps.setString(2,"kalpana");
			ps.setString(3,"female");
			ps.setInt(4,40000);
			ps.addBatch();
			if (i % 10 == 0) {
				ps.executeBatch();
				conn.commit();
			}
		}
		
	} catch (SQLException e1) {
		try {
			conn.rollback();
		} catch (SQLException e2) {
			e2.printStackTrace();
		}
		e1.printStackTrace();
	}
		
	}

	@Override
	public void createTable() {
	   String query="create table emp2 (id int primary key,name varchar(20),gender varchar(10),salary int)";
		try (PreparedStatement ps =conn.prepareStatement(query)){
			ps.executeUpdate();
			System.out.print("Created");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
