package ca.gbc.comp3074.echavarria_jorge;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "orders")
public class Order {

    @PrimaryKey(autoGenerate = true)
    public int orderId;

    public String customerName;
    public String phone;
    public String pickupTime;
    public String items;
    public double total;
    public String status;

    public Order() {
    }
}