package edu.mce.gugan.mobileshop.repositories;

import edu.mce.gugan.mobileshop.interfaces.MobileCRUD;
import edu.mce.gugan.mobileshop.models.Mobile;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MobileRepository implements MobileCRUD {

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private static final String URL =
            "jdbc:mysql://localhost:3306/mobile_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "cse123";

    @Override
    public int createMobile(Mobile mobile) {
        String sql =
                "INSERT INTO mobiles (brand, model, year_launched, price) VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobile.getBrand());
            ps.setString(2, mobile.getModel());
            ps.setInt(3, mobile.getYearLaunched());
            ps.setDouble(4, mobile.getPrice());

            return ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return 0;
    }

    @Override
    public List<Mobile> readMobiles() {
        List<Mobile> list = new ArrayList<>();
        String sql = "SELECT * FROM mobiles";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Mobile m = new Mobile();
                m.setId(rs.getLong("id"));
                m.setBrand(rs.getString("brand"));
                m.setModel(rs.getString("model"));
                m.setYearLaunched(rs.getInt("year_launched"));
                m.setPrice(rs.getDouble("price"));
                list.add(m);
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    @Override
    public int updateMobiles(Mobile mobile) {
        String sql =
                "UPDATE mobiles SET brand=?, model=?, year_launched=?, price=? WHERE id=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mobile.getBrand());
            ps.setString(2, mobile.getModel());
            ps.setInt(3, mobile.getYearLaunched());
            ps.setDouble(4, mobile.getPrice());
            ps.setLong(5, mobile.getId());

            return ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return 0;
    }

    @Override
    public int deleteMobiles(Long id) {
        String sql = "DELETE FROM mobiles WHERE id=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return 0;
    }

    @Override
    public Mobile readMobile(Long id) {
        return null; // optional
    }
}
