package com.clinic.dao;

import com.clinic.model.Doctor;
import java.sql.*;
import java.util.*;
public class DoctorDao {
    public List<Doctor> findAll() throws SQLException,ClassNotFoundException{
        Class.forName("org.mariadb.jdbc.Driver");
        List<Doctor> doctors = new ArrayList<>();
        try(Connection con=DriverManager.getConnection("jdbc:mariadb://localhost:3306/clinic","root","");
        PreparedStatement ps=con.prepareStatement("SELECT id,name,specialization FROM doctors");
        ResultSet rs= ps.executeQuery()){
            while(rs.next()){
                doctors.add(new Doctor(rs.getInt("id"),rs.getString("name"),rs.getString("specialization")));
            }
        }
        return doctors;
    }
}
