package com.clinic.dao;

import com.clinic.util.DBUtil;
import com.clinic.model.Doctor;
import java.sql.*;
import java.util.*;
public class DoctorDao {
    public List<Doctor> findAll() throws SQLException,ClassNotFoundException{
        List<Doctor> doctors = new ArrayList<>();
        try(Connection con = DBUtil.getConnection();
        PreparedStatement ps=con.prepareStatement("SELECT id,name,specialization FROM doctors");
        ResultSet rs= ps.executeQuery()){
            while(rs.next()){
                doctors.add(new Doctor(rs.getInt("id"),rs.getString("name"),rs.getString("specialization")));
            }
        }
        return doctors;
    }
}
