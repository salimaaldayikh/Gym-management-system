/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.sql.Connection;
import java.sql.PreparedStatement;


/**
 *
 * @author Admin
 */
public class PaymentDAO {


    public static void insertPayment(
            int memberId,
            double amount,
            String date) {

        try {

            Connection con =
                    DatabaseConnection.connect();

            String sql =
              "INSERT INTO payments(member_id,amount,payment_date) VALUES(?,?,?)";

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setInt(1, memberId);
            pst.setDouble(2, amount);
            pst.setString(3, date);

            pst.executeUpdate();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
    public static java.sql.ResultSet getAllPayments() {

    try {

        Connection con = DatabaseConnection.connect();

        String sql = "SELECT * FROM payments";

        PreparedStatement pst = con.prepareStatement(sql);

        return pst.executeQuery();

    } catch (Exception e) {

        System.out.println(e);

        return null;
    }
}
    public static void deletePayment(int id) {

    try {

        Connection con = DatabaseConnection.connect();

        String sql = "DELETE FROM payments WHERE id=?";

        PreparedStatement pst = con.prepareStatement(sql);

        pst.setInt(1, id);

        pst.executeUpdate();

    } catch (Exception e) {

        System.out.println(e);
    }
}
    public static void updatePayment(
        int id,
        int memberId,
        double amount,
        String date) {

    try {

        Connection con = DatabaseConnection.connect();

        String sql =
                "UPDATE payments SET member_id=?, amount=?, payment_date=? WHERE id=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setInt(1, memberId);
        pst.setDouble(2, amount);
        pst.setString(3, date);
        pst.setInt(4, id);

        pst.executeUpdate();

    } catch (Exception e) {

        System.out.println(e);
    }
}
}   

