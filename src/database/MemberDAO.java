package database;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MemberDAO {

    public static void insertmember(String name, int age, String phone) {

        try {

            Connection con = DatabaseConnection.connect();

            String sql = "INSERT INTO members(name, age, phone) VALUES(?,?,?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setString(3, phone);

            pst.executeUpdate();

            System.out.println("Member Added Successfully");

        } catch (Exception e) {

            System.out.println(e);
        }
    }
    public static java.sql.ResultSet getAllMembers() {

    try {

        Connection con = DatabaseConnection.connect();

        String sql = "SELECT * FROM members";

        PreparedStatement pst = con.prepareStatement(sql);

        return pst.executeQuery();

    } catch (Exception e) {

        System.out.println(e);

        return null;
    }
}
    public static void deleteMember(int id) {

    try {

        Connection con = DatabaseConnection.connect();

        String sql = "DELETE FROM members WHERE id=?";

        PreparedStatement pst = con.prepareStatement(sql);

        pst.setInt(1, id);

        pst.executeUpdate();

        System.out.println("Member Deleted");

    } catch (Exception e) {

        System.out.println(e);
    }
}
   
   public static void updateMember(
        int id,
        String name,
        int age,
        String phone) {

    try {

        Connection con = DatabaseConnection.connect();

        String sql =
                "UPDATE members SET name=?, age=?, phone=? WHERE id=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1, name);
        pst.setInt(2, age);
        pst.setString(3, phone);
        pst.setInt(4, id);

        pst.executeUpdate();

        System.out.println("Member Updated");

    } catch (Exception e) {

        System.out.println(e);
    }
} 
    
}
