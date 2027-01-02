package com.clinic.dao;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;
import com.clinic.util.DBUtil;

public class UserDao{

    public String findRole(String email) throws SQLException,ClassNotFoundException{
        try(Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT role FROM users WHERE email=?")){
            ps.setString(1,email);
            try(ResultSet rs =ps.executeQuery()){
                return rs.next() ? rs.getString("role") : null;
            }
        }
    }
    public String checkLogin(String email,String password)throws SQLException,ClassNotFoundException{
        String sql = "SELECT name,password_hash FROM users WHERE email = ?";

        try(Connection con = DBUtil.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1, email);
            try(ResultSet rs=ps.executeQuery()){
                if(rs.next() && BCrypt.checkpw(password,rs.getString("password_hash"))){
                    return rs.getString("name");
                }
            }
        }
        return null;

    }
    public void save(String name,String email,String phone,String password) throws SQLException,ClassNotFoundException{
        String sql="INSERT INTO users(name,email,phone,password_hash) VALUES (?,?,?,?)";

        try (Connection con = DBUtil.getConnection();
        PreparedStatement ps= con.prepareStatement(sql)){
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, BCrypt.hashpw(password, BCrypt.gensalt()));
            ps.executeUpdate();
        }
    
    }
}