/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

/**
 *
 * @author Admin
 */
import model.Product; 
import dal.DBContext; 
import java.sql.*; 
import java.util.List;

public class AdminDAO {

    public List<Product> getAllProducts() {
        return new ProductDAO().getProductsByCondition("ORDER BY p.id DESC", 1000);
    }

    public void deleteProduct(int id) {
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM Products WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
        }
    }

    public void saveProduct(Product p) {
        String sql = p.getId() == 0 ? "INSERT INTO Products(name,price,image_url,target_gender,available_sizes,color,is_featured,category_id) VALUES(?,?,?,?,?,?,?,?)" : "UPDATE Products SET name=?, price=?, image_url=?, target_gender=?, available_sizes=?, color=?, is_featured=?, category_id=? WHERE id=?";
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setString(3, p.getImageUrl());
            ps.setString(4, p.getTargetGender());
            ps.setString(5, p.getAvailableSizes());
            ps.setString(6, p.getColor());
            ps.setBoolean(7, p.isFeatured());
            ps.setInt(8, p.getCategory().getId());
            if (p.getId() != 0) {
                ps.setInt(9, p.getId());
            }
            ps.executeUpdate();
        } catch (Exception e) {
        }
    }

    public Object[] getStatistics() {
        Object[] s = new Object[5];
        String sql = "SELECT COUNT(*), SUM(sold_quantity), AVG(price), MAX(price), MIN(price) FROM Products";
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                s[0] = rs.getInt(1);
                s[1] = rs.getInt(2);
                s[2] = rs.getDouble(3);
                s[3] = rs.getDouble(4);
                s[4] = rs.getDouble(5);
            }
        } catch (Exception e) {
        }
        return s;
    }
}
