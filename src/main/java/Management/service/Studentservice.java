package Management.service;



import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Management.entity.*;


public class Studentservice {

    private static Connection connection;

    static {
        try {
            Class.forName("org.postgresql.Driver");
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/SchoolManagement?user=postgres&password=123");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   
    public int save(Student st) {
        try {
            String sql = "insert into students values(?,?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, st.getId());
            ps.setString(2, st.getName());
            ps.setInt(3, st.getAge());
            return ps.executeUpdate();
            
        } catch (Exception e) {
            return 0;
        }
    }

   
    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();
        try {
            String sql = "select * from students";
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Student(
                		   rs.getInt("id"),
                           rs.getString("name"),
                           rs.getInt("age")));
            }
        } catch (Exception e) {}
        return list;
    }

    
    public int delete(int id) {
        try {
            String sql = "delete from students where id=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (Exception e) {
            return 0;
        }
    }

    
    public Student getById(int id) {
        try {
            String sql = "select * from students where id=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return new Student(rs.getInt(1), rs.getString(2), rs.getInt(3));

        } catch (Exception e) {}
        return null;
    }

    
    public int update(Student st) {
        try {
            String sql = "update students set name=?, age=? where id=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, st.getName());
            ps.setInt(2, st.getAge());
            ps.setInt(3, st.getId());
            return ps.executeUpdate();
        } catch (Exception e) {
            return 0;
        }
    }
}
