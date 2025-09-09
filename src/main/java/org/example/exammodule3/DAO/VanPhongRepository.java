package org.example.exammodule3.DAO;

import org.example.exammodule3.model.VanPhong;
import org.example.exammodule3.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VanPhongRepository {

    public static final String INSERT = "INSERT INTO MatBang " +
            "(maMB, dienTich, trangThai, tang, loaiVanPhong, giaChoThue, ngayBatDau, ngayKetThuc) " +
            "VALUES (?,?,?,?,?,?,?,?)";
    public static final String SELECT_ALL = "SELECT * FROM MatBang";
    public static final String DELETE = "DELETE FROM MatBang WHERE maMB = ?";

    public List<VanPhong> findAll() {
        List<VanPhong> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new VanPhong(
                        rs.getString("maMB"),
                        rs.getDouble("dienTich"),
                        rs.getString("trangThai"),
                        rs.getInt("tang"),
                        rs.getString("loaiVanPhong"),
                        rs.getDouble("giaChoThue"),
                        rs.getDate("ngayBatDau"),
                        rs.getDate("ngayKetThuc")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // lưu từ post
    public void save(VanPhong vp) {

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT)) {

            ps.setString(1, vp.getMaMB());
            ps.setDouble(2, vp.getDienTich());
            ps.setString(3, vp.getTrangThai());
            ps.setInt(4, vp.getTang());
            ps.setString(5, vp.getLoaiVanPhong());
            ps.setDouble(6, vp.getGiaChoThue());
            ps.setDate(7, vp.getNgayBatDau());

            if (vp.getNgayKetThuc() != null) {
                ps.setDate(8, vp.getNgayKetThuc());
            } else {
                ps.setNull(8, Types.DATE); // cho phép null khhi form nhận
            }

            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("ErrorCode: " + e.getErrorCode());
            e.printStackTrace();
        }
    }

    // Xóa
    public void delete(String maMB) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE)) {

            ps.setString(1, maMB);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // tìm kiếm theeo loại văn phòng, giá, tầng
    public List<VanPhong> search(String loaiVanPhong, Double gia, Integer tang) {
        List<VanPhong> list = new ArrayList<>();

        // luôn tạo mới câu lệnh sql để có thể tìm kiếm
        StringBuilder sql = new StringBuilder("SELECT * FROM MatBang WHERE 1=1");

        if (loaiVanPhong != null && !loaiVanPhong.trim().isEmpty()) {
            sql.append(" AND loaiVanPhong = ?");
        }
        if (gia != null) {
            sql.append(" AND giaChoThue < ?");
        }
        if (tang != null) {
            sql.append(" AND tang = ?");
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int index = 1;
            if (loaiVanPhong != null && !loaiVanPhong.trim().isEmpty()) {
                ps.setString(index++, loaiVanPhong);
            }
            if (gia != null) {
                ps.setDouble(index++, gia);
            }
            if (tang != null) {
                ps.setInt(index++, tang);
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new VanPhong(
                        rs.getString("maMB"),
                        rs.getDouble("dienTich"),
                        rs.getString("trangThai"),
                        rs.getInt("tang"),
                        rs.getString("loaiVanPhong"),
                        rs.getDouble("giaChoThue"),
                        rs.getDate("ngayBatDau"),
                        rs.getDate("ngayKetThuc")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

}
