package com.clinic.dao;
import java.sql.*;
import java.util.*;

public class QueueDao {
    private Connection connect() throws SQLException,ClassNotFoundException{
        Class.forName("org.mariadb.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mariadb://localhost:3306/clinic","root","");
    }

    public List<Map<String, Object>> liveStatus(String email)
        throws SQLException, ClassNotFoundException {
    List<Map<String, Object>> list = new ArrayList<>();
    String sql = "SELECT d.name AS doctor, a.token_no, a.status, "
            + "COALESCE((SELECT MIN(x.token_no) FROM appointments x "
            + "  WHERE x.doctor_id = a.doctor_id AND x.appt_date = a.appt_date "
            + "  AND x.status = 'IN_CONSULTATION'), 0) AS serving, "
            + "(SELECT COUNT(*) FROM appointments y "
            + "  WHERE y.doctor_id = a.doctor_id AND y.appt_date = a.appt_date "
            + "  AND y.token_no < a.token_no AND y.status NOT IN ('DONE','CANCELLED')) AS ahead "
            + "FROM appointments a "
            + "JOIN doctors d ON a.doctor_id = d.id "
            + "JOIN users u ON a.patient_id = u.id "
            + "WHERE u.email = ? AND a.appt_date = CURDATE() " 
            + "AND a.status NOT IN ('DONE','CANCELLED') "                        
            + "ORDER BY a.slot_time";
    try (Connection con = connect();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, email);                              // fill in the ?
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {                              // one row per appointment
                list.add(Map.of(
                        "doctor", rs.getString("doctor"),
                        "token", rs.getInt("token_no"),
                        "status", rs.getString("status"),
                        "serving", rs.getInt("serving"),
                        "ahead", rs.getInt("ahead")));
            }
        }
    }
    return list;
}


    public List<Map<String,Object>> today() throws SQLException,ClassNotFoundException{
        List<Map<String,Object>> list= new ArrayList<>();
        String sql= "SELECT a.id,a.token_no,a.status,u.name AS patient, d.name AS doctor "
        +"FROM appointments a "
        +"JOIN users u on a.patient_id = u.id "
        +"JOIN doctors d ON a.doctor_id = d.id "
        +"WHERE a.appt_date = CURDATE() "
        +"AND a.status<> 'CANCELLED' "
        +"ORDER BY d.name,a.token_no ";

        try(Connection con= connect();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs= ps.executeQuery()){
            while(rs.next()){
                list.add(Map.of(
                    "id",rs.getInt("id"),
                    "token",rs.getInt("token_no"),
                    "status",rs.getString("status"),
                    "patient",rs.getString("patient"),
                    "doctor",rs.getString("doctor")
                ));
            }
        }
        return list;
    }

    public void advance(int id,String current) throws SQLException,ClassNotFoundException{
        String sql ="UPDATE appointments SET status = CASE status "
                    +"WHEN 'BOOKED' THEN 'CHECKED_IN' "
                    +"WHEN 'CHECKED_IN' THEN 'IN_CONSULTATION' "
                    +"ELSE 'DONE' END "
                    +"WHERE id = ? AND status = ? ";
        try(Connection con = connect();
            PreparedStatement ps=con.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.setString(2, current);
            ps.executeUpdate();
     }
    }
}
