package com.sms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.sms.model.Student;

public class StudentDAO {

    Connection connection = null;

    // SAVE STUDENT
    public boolean saveStudent(Student obj) {

        try {

            connection = ConnectionManager.getConnection();

            String query =
            "insert into student(name,email,course,mobile) values(?,?,?,?)";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, obj.getName());
            ps.setString(2, obj.getEmail());
            ps.setString(3, obj.getCourse());
            ps.setString(4, obj.getMobile());

            int count = ps.executeUpdate();

            if(count > 0) {
                return true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public Student getStudentByEmail(String email) {

    	Student student = new Student();

    	try {

    		connection =
    				ConnectionManager.getConnection();

    		String query =
    		"select * from student where email=?";

    		PreparedStatement ps =
    				connection.prepareStatement(query);

    		ps.setString(1, email);

    		ResultSet rs = ps.executeQuery();

    		if(rs.next()) {

    			student.setId(rs.getInt(1));
    			student.setName(rs.getString(2));
    			student.setEmail(rs.getString(3));
    			student.setCourse(rs.getString(4));
    			student.setMobile(rs.getString(5));
    		}

    	} catch(Exception e) {

    		e.printStackTrace();
    	}

    	return student;
    }

    // GET ALL STUDENTS
    public List<Student> getAllStudents() {

        List<Student> list = new ArrayList<Student>();

        try {

            connection = ConnectionManager.getConnection();

            String query = "select * from student";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Student s = new Student();

                s.setId(rs.getInt(1));
                s.setName(rs.getString(2));
                s.setEmail(rs.getString(3));
                s.setCourse(rs.getString(4));
                s.setMobile(rs.getString(5));

                list.add(s);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public boolean editStudent(Student obj) {

    	try {

    		connection = ConnectionManager.getConnection();

    		String query =
    		"update student set name=?,email=?,course=?,mobile=? where id=?";

    		PreparedStatement ps =
    				connection.prepareStatement(query);

    		ps.setString(1, obj.getName());
    		ps.setString(2, obj.getEmail());
    		ps.setString(3, obj.getCourse());
    		ps.setString(4, obj.getMobile());
    		ps.setInt(5, obj.getId());

    		int count = ps.executeUpdate();

    		if(count > 0) {
    			return true;
    		}

    	} catch(Exception e) {
    		e.printStackTrace();
    	}

    	return false;
    }
    public Student searchStudent(String email) {

    	Student student = new Student();

    	try {

    		connection = ConnectionManager.getConnection();

    		String query =
    		"select * from student where email=?";

    		PreparedStatement ps =
    				connection.prepareStatement(query);

    		ps.setString(1, email);

    		ResultSet rs = ps.executeQuery();

    		if(rs.next()) {

    			student.setId(rs.getInt(1));
    			student.setName(rs.getString(2));
    			student.setEmail(rs.getString(3));
    			student.setCourse(rs.getString(4));
    			student.setMobile(rs.getString(5));

    		}

    	} catch(Exception e) {
    		e.printStackTrace();
    	}

    	return student;
    }
    public boolean userLogin(String email,
    		String mobile) {

    	boolean status = false;

    	try {

    		connection =
    				ConnectionManager.getConnection();

    		String query =
    		"select * from student where email=? and mobile=?";

    		PreparedStatement ps =
    				connection.prepareStatement(query);

    		ps.setString(1, email);
    		ps.setString(2, mobile);

    		ResultSet rs = ps.executeQuery();

    		if(rs.next()) {
    			status = true;
    		}

    	} catch(Exception e) {
    		e.printStackTrace();
    	}

    	return status;
    }

    // DELETE STUDENT
    public boolean deleteStudent(int id) {

        try {

            connection = ConnectionManager.getConnection();

            String query =
                    "delete from student where id=?";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1, id);

            int count = ps.executeUpdate();

            if(count > 0) {
                return true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}