package dataAccessLayer;

import model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;;

public class ProductDA {
    public void addProduct(Product product) {
        String sql="Insert into product (name,price,stock) values(?,?,?)";
        try(Connection conn=ConnectionFactory.getConnection()){
            PreparedStatement statement=conn.prepareStatement(sql);
            statement.setString(1,product.getName());
            statement.setInt(2,product.getPrice());
            statement.setInt(3,product.getStock());
            statement.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void removeProduct(int productId) {
        String sql="delete from product where id=?";
        try(Connection conn=ConnectionFactory.getConnection()){
            PreparedStatement statement=conn.prepareStatement(sql);
            statement.setInt(1,productId);
            statement.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void updateProduct(Product product) {
        String sql="update product set name=?,price=? where id=?";
        try(Connection conn=ConnectionFactory.getConnection()){
            PreparedStatement statement=conn.prepareStatement(sql);
            statement.setString(1,product.getName());
            statement.setInt(2,product.getPrice());
            statement.setInt(3,product.getId());
            statement.setInt(4,product.getStock());
            statement.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "select * from product";
        try (Connection conn = ConnectionFactory.getConnection()) {
            PreparedStatement statement = conn.prepareStatement(sql);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                products.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("price"),
                        rs.getInt("stock")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }

    public Product getProductById(int productId) {
        String sql = "select * from product where id=?";
        try (Connection conn = ConnectionFactory.getConnection()) {
            PreparedStatement statement = conn.prepareStatement(sql);
            statement.setInt(1, productId);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                return new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("price"),
                        rs.getInt("stock")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
