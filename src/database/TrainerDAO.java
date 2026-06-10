/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package database;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TrainerDAO {

    public static void insertTrainer(
            String name,
            String specialty,
            String phone) {

        try {

            Connection con = DatabaseConnection.connect();

            String sql =
              "INSERT INTO trainers(name,specialty,phone) VALUES(?,?,?)";

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setString(1, name);
            pst.setString(2, specialty);
            pst.setString(3, phone);

            pst.executeUpdate();

            System.out.println("Trainer Added");

        } catch (Exception e) {

            System.out.println(e);
        }
    }
    public static java.sql.ResultSet getAllTrainers() {

    try {

        Connection con = DatabaseConnection.connect();

        String sql = "SELECT * FROM trainers";

        PreparedStatement pst = con.prepareStatement(sql);

        return pst.executeQuery();

    } catch (Exception e) {

        System.out.println(e);

        return null;
    }
}
    public static void deleteTrainer(int id) {

    try {

        Connection con =
                DatabaseConnection.connect();

        String sql =
                "DELETE FROM trainers WHERE id=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setInt(1, id);

        pst.executeUpdate();

    } catch (Exception e) {

        System.out.println(e);
    }
}
    public static void updateTrainer(
        int id,
        String name,
        String specialty,
        String phone) {

    try {

        Connection con =
                DatabaseConnection.connect();

        String sql =
          "UPDATE trainers SET name=?, specialty=?, phone=? WHERE id=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1, name);
        pst.setString(2, specialty);
        pst.setString(3, phone);
        pst.setInt(4, id);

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

    

