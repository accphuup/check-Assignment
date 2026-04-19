/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Category;
import model.Product;
import dal.DBContext;

/**
 *
 * @author Admin
 */
public class ProductDAO {

    public Product mapProduct(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setPrice(rs.getDouble("price"));
        p.setDescription(rs.getString("description"));
        p.setImageUrl(rs.getString("image_url"));
        p.setTargetGender(rs.getString("target_gender"));
        p.setAvailableSizes(rs.getString("available_sizes"));
        p.setColor(rs.getString("color"));
        p.setCreatedDate(rs.getDate("created_date"));
        p.setSoldQuantity(rs.getInt("sold_quantity"));
        p.setisFeatured(rs.getBoolean("is_featured"));
        Category c = new Category();
        c.setId(rs.getInt("category_id"));
        c.setName(rs.getString("category_name"));
        p.setCategory(c);
        return p;
    }

    public List<Product> getProductsByCondition(String cond, int limit) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT TOP " + limit + " p.*, c.name as category_name FROM Products p JOIN Categories c ON p.category_id=c.id " + cond;
        try (
                Connection c = DBContext.getConnection(); 
                PreparedStatement ps = c.prepareStatement(sql); 
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapProduct(rs));
            }
        } catch (Exception e) {
        }
        return list;
    }

    public List<Product> getFeaturedProducts() {
        return getProductsByCondition("WHERE p.is_featured=1 ORDER BY p.id DESC", 4);
    }

    public List<Product> getNewProducts() {
        return getProductsByCondition("ORDER BY p.created_date DESC", 4);
    }

    public List<Product> getBestSellingProducts() {
        return getProductsByCondition("ORDER BY p.sold_quantity DESC", 4);
    }

    public Product getProductById(int id) {
        String sql = "SELECT p.*, c.name as category_name FROM Products p JOIN Categories c ON p.category_id=c.id WHERE p.id=?";
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapProduct(rs);
                }
            }
        } catch (Exception e) {
        }
        return null;
    }

    public List<Product> getSimilarProducts(int catId, int pId) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT TOP 4 p.*, c.name as category_name FROM Products p JOIN Categories c ON p.category_id=c.id WHERE p.category_id=? AND p.id<>?";
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, catId);
            ps.setInt(2, pId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapProduct(rs));
                }
            }
        } catch (Exception e) {
        }
        return list;
    }

    public List<Product> getProductsAdvanced(String kw, String col, String sort, int page, int size) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT p.*, c.name as category_name FROM Products p JOIN Categories c ON p.category_id=c.id WHERE 1=1 ";
        if (kw != null && !kw.isEmpty()) {
            sql += " AND p.name LIKE ? ";
        }
        if (col != null && !col.isEmpty()) {
            sql += " AND p.color = ? ";
        }
        if ("price_asc".equals(sort)) {
            sql += " ORDER BY p.price ASC ";
        } else if ("price_desc".equals(sort)) {
            sql += " ORDER BY p.price DESC ";
        } else {
            sql += " ORDER BY p.id DESC ";
        }
        sql += " OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            int idx = 1;
            if (kw != null && !kw.isEmpty()) {
                ps.setString(idx++, "%" + kw + "%");
            }
            if (col != null && !col.isEmpty()) {
                ps.setString(idx++, col);
            }
            ps.setInt(idx++, (page - 1) * size);
            ps.setInt(idx, size);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapProduct(rs));
                }
            }
        } catch (Exception e) {
        }
        return list;
    }

    public int countTotalProducts(String kw, String col) {
        String sql = "SELECT COUNT(*) FROM Products WHERE 1=1 ";
        if (kw != null && !kw.isEmpty()) {
            sql += " AND name LIKE ? ";
        }
        if (col != null && !col.isEmpty()) {
            sql += " AND color = ? ";
        }
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            int idx = 1;
            if (kw != null && !kw.isEmpty()) {
                ps.setString(idx++, "%" + kw + "%");
            }
            if (col != null && !col.isEmpty()) {
                ps.setString(idx++, col);
            }
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (Exception e) {
        }
        return 0;
    }
}
