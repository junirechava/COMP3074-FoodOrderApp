package ca.gbc.comp3074.echavarria_jorge;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface OrderDao {

    @Insert
    long insert(Order order);

    @Query("SELECT * FROM orders ORDER BY orderId DESC")
    List<Order> getAllOrders();
}