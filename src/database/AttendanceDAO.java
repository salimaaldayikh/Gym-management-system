/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;


import java.sql.Connection;
import java.sql.PreparedStatement;

public class AttendanceDAO {

    public static void addAttendance(
            int memberId,
            String attendancedate) {

        try {

            Connection con =
                    DatabaseConnection.connect();

            String sql =
              "INSERT INTO attendance(member_id, attendance_date) VALUES(?,?)";

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setInt(1, memberId);
            pst.setString(2, attendancedate);

            pst.executeUpdate();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
    public static java.sql.ResultSet getAllAttendance() {

    try {

        Connection con = DatabaseConnection.connect();

        String sql = "SELECT * FROM attendance";

        PreparedStatement pst = con.prepareStatement(sql);

        return pst.executeQuery();

    } catch (Exception e) {

        System.out.println(e);

        return null;
    }
}
    public static void deleteAttendance(int id) {

    try {

        Connection con = DatabaseConnection.connect();

        String sql =
                "DELETE FROM attendance WHERE id=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setInt(1, id);

        pst.executeUpdate();

    } catch (Exception e) {

        System.out.println(e);
    }
}
    public static void UpdateAttendance(
        int id,
        int memberId,
        String attendancedate) {

    try {

        Connection con = DatabaseConnection.connect();

        String sql =
            "UPDATE attendance SET member_id=?, date=? WHERE id=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setInt(1, memberId);
        pst.setString(2, attendancedate);
        pst.setInt(3, id);

        pst.executeUpdate();

    } catch (Exception e) {

        System.out.println(e);
    }
}
}

/**
 *
 * @author Admin
 */
