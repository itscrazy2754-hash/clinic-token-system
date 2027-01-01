package com.clinic.dao;
import java.sql.*;
import java.time.*;

public class AppointmentDao {
    public int book(int doctorId,String email,LocalDate date,LocalTime time) throws SQLException,ClassNotFoundException{
        Class.forName("org.mariadb.jdbc.Driver");

        try(Connection con=DriverManager.getConnection("jdbc:mariadb://localhost:3306/clinic","root","")){
            int token;
            try(PreparedStatement ps = con.prepareStatement("SELECT start_time,end_time,slot_minutes FROM doctors WHERE id=?")){
                ps.setInt(1, doctorId);
                try(ResultSet rs=ps.executeQuery()){
                    if(!rs.next()) return -1;
                    LocalTime start = rs.getTime("start_time").toLocalTime();
                    LocalTime end= rs.getTime("end_time").toLocalTime();
                    int length = rs.getInt("slot_minutes");
                    long minutes = Duration.between(start,time).toMinutes();
                    if(time.isBefore(start) || time.isBefore(end) || minutes % length !=0){
                        return -1;
                    }
                    token = (int) (minutes/length) + 1;
                }
            }
          try (PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO appointments (doctor_id, patient_id, appt_date, slot_time, token_no) "
                    + "SELECT ?, id, ?, ?, ? FROM users WHERE email = ?")) {
                ps.setInt(1, doctorId);
                ps.setDate(2, Date.valueOf(date));
                ps.setTime(3, Time.valueOf(time));
                ps.setInt(4, token);
                ps.setString(5, email);
                return ps.executeUpdate() == 1 ? token : -1;
            }    
        }
    }
}
