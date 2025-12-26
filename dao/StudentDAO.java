package dao;

import util.DBConnection;
import model.Student;
import java.util.*;
import java.sql.*;

public class StudentDAO {

//insert a student

public boolean addStudent(Student s){
    String sql = "INSERT INTO STUDENT(name,age,email) VALUES (?,?,?)";

    try (Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1,s.getName());
            ps.setInt(2,s.getAge());
            ps.setString(3,s.getEmail());

            return ps.executeUpdate() > 0;
        }
        catch(Exception e){
            System.out.println("Add error : " + e.getMessage());
            return false;
        }
}

//update a student

public boolean updateStudent(Student s){
    String sql = "UPDATE student SET name=?, age=?, email=? where id=?";

    try (Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1,s.getName());
        ps.setInt(2,s.getAge());
        ps.setString(3,s.getEmail());
        ps.setInt(4,s.getId());

        return ps.executeUpdate() > 0;
    }
    catch(Exception e){
        System.out.println("Update error : " + e.getMessage());
        return false;
    }
}

//delete a student 

public boolean deleteStudent(int id){
    String sql = "DELETE from student where id = ?";

    try (Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1,id);

        return ps.executeUpdate() > 0;
    }
    catch(Exception e){
        System.out.println("Delete error : " + e.getMessage());
        return false;
    }
}

//search a student

public Student searchStudent(String name){
    String sql = "SELECT * FROM student where name = ?";

    Student student = null;

    try (Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1,name);

        ResultSet rs = ps.executeQuery();
        while(rs.next()){
            student = new Student(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getInt("age"),
            rs.getString("email"));
        }
    }
    catch(Exception e){
        e.printStackTrace();
    }
    return student;
}

//display all students 

public List<Student> getAllStudent(){
    List<Student> list = new ArrayList<>();
    String sql = "SELECT * FROM student";

    try (Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)) {
        ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Student s = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("email")
                );
                list.add(s);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return list;
}

}