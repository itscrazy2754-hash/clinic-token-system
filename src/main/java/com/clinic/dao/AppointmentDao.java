package com.clinic.dao;
import java.sql.*;
import java.time.*;
import java.util.*;
import java.sql.Date;
import com.clinic.util.DBUtil;
public class AppointmentDao {
    public int book(int doctorId,String email,LocalDate date,LocalTime time) throws SQLException,ClassNotFoundException{
        try(Connection con = DBUtil.getConnection()){
            int token;
            try(PreparedStatement ps = con.prepareStatement("SELECT start_time,end_time,slot_minutes FROM doctors WHERE id=?")){
                ps.setInt(1, doctorId);
                try(ResultSet rs=ps.executeQuery()){
                    if(!rs.next()) return -1;
                    LocalTime start = rs.getTime("start_time").toLocalTime();
                    LocalTime end= rs.getTime("end_time").toLocalTime();
                    int length = rs.getInt("slot_minutes");
                    long minutes = Duration.between(start,time).toMinutes();
                    if(time.isBefore(start) || !time.isBefore(end) || minutes % length !=0){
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

    public void cancel(int id,String email)throws SQLException,ClassNotFoundException{
        Class.forName("org.mariadb.jdbc.Driver");
        String sql="UPDATE appointments SET status='CANCELLED' "+"WHERE id= ? and status = 'BOOKED' "
                    +"AND patient_id = (SELECT id FROM users WHERE email=?)";
        
        try(Connection con=DriverManager.getConnection("jdbc:mariadb://localhost:3306/clinic","root","");
            PreparedStatement ps=con.prepareStatement(sql)){
                ps.setInt(1,id);
                ps.setString(2, email);
                ps.executeUpdate();
            }

    }

    public List<Map<String,Object>> findByEmail(String email) throws SQLException,ClassNotFoundException{
        Class.forName("org.mariadb.jdbc.Driver");
        String sql = "SELECT a.id,d.name, a.appt_date, a.slot_time, a.token_no, a.status "
        +"FROM appointments a "
        +"JOIN doctors d ON a.doctor_id = d.id "
        +"JOIN users u on a.patient_id = u.id "
        +"WHERE u.email= ? "
        +"ORDER BY a.appt_date, a.slot_time";

       List<Map<String,Object>> list = new ArrayList<>();

       try(Connection con = DriverManager.getConnection("jdbc:mariadb://localhost:3306/clinic","root","");
       PreparedStatement ps= con.prepareStatement(sql)){
        ps.setString(1, email);
        try(ResultSet rs= ps.executeQuery()){
            while(rs.next()){
                list.add(Map.of(
                    "id",rs.getInt("id"),
                    "doctor",rs.getString("name"),
                    "date",rs.getString("appt_date"),
                    "time",rs.getString("slot_time"),
                    "token",rs.getInt("token_no"),
                    "status",rs.getString("status")));
            }
        }
       }
       return list;

    }

    public List<LocalTime> freeSlots(int doctorId,LocalDate date) throws SQLException,ClassNotFoundException{
        Class.forName("org.mariadb.jdbc.Driver");
        List<LocalTime> free = new ArrayList<>();
        Set<LocalTime> booked = new HashSet<>();

        try(Connection con=DriverManager.getConnection("jdbc:mariadb://localhost:3306/clinic","root","")){
            try(PreparedStatement ps = con.prepareStatement("SELECT slot_time FROM appointments "+"WHERE doctor_id= ? AND appt_date = ? AND status <> 'CANCELLED'")){
                ps.setInt(1, doctorId);
                ps.setDate(2, Date.valueOf(date));
                try(ResultSet rs= ps.executeQuery()){
                    while(rs.next()){
                        booked.add(rs.getTime("slot_time").toLocalTime());
                    }
                }
            }

            try(PreparedStatement ps= con.prepareStatement("SELECT start_time,end_time,slot_minutes FROM doctors WHERE id=?")){
                ps.setInt(1,doctorId);
                try(ResultSet rs  = ps.executeQuery()){
                    if(rs.next()){
                        LocalTime end= rs.getTime("end_time").toLocalTime();
                        int length= rs.getInt("slot_minutes");
                        for(LocalTime t= rs.getTime("start_time").toLocalTime();
                    t.isBefore(end); t=t.plusMinutes(length)){
                        if(!booked.contains(t) && LocalDateTime.of(date,t).isAfter(LocalDateTime.now())){
                            free.add(t);
                        }
                    }
                    }
                }
            }
        }
         return free;
    }
    
}
