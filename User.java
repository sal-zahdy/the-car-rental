/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package car_rental;

/**
 *
 * @author Alzah
 */
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;




public class User extends Person {
    private int current_rents;
    private int rents;
    private String password; // Added password field

    // Lists to store bookings
    private ArrayList<Booking> currentBookings;
    private ArrayList<Booking> rentalHistory;

    // Updated Constructor
    public User(String name, String id, String phone_number, String email, String password) {
        super(name, id, phone_number, email);
        this.password = password;
        this.current_rents = 0;
        this.rents = 0;
        this.currentBookings = new ArrayList<>();
        this.rentalHistory = new ArrayList<>();
    }
    
    // Overloaded constructor for legacy calls (sets default password)
    public User(String name, String id, String phone_number, String email) {
        this(name, id, phone_number, email, "1234"); 
    }

    public String getPassword() { return password; }
    public ArrayList<Booking> getCurrentBookings() { return currentBookings; }
    public ArrayList<Booking> getRentalHistory() { return rentalHistory; }

    public Booking rentVehicle(Vehicle v, int rentType, int amount) throws VehicleNotAvailableException {
        if (!v.isAvailable())
            throw new VehicleNotAvailableException("Vehicle not available");

        if (current_rents >= 3)
            throw new IllegalStateException("Rent limit reached");

        int price = v.calculatePrice(rentType, amount);

        v.setAvailable(false);
        current_rents++;
        rents++;

        // Fixed Constructor Call (9 arguments)
        Booking booking = new Booking("B" + System.currentTimeMillis(), this, v,
                new Date(), null, price, false, rentType, amount);
        
        currentBookings.add(booking);
        return booking;
    }

    // New method to handle return by index
    public void returnVehicle(int index) {
        if (index < 0 || index >= currentBookings.size()) {
            throw new IllegalArgumentException("Invalid booking index");
        }
        Booking b = currentBookings.get(index);
        Vehicle v = b.getVehicle(); // Assuming you add getVehicle() to Booking.java, or access it directly if package-private
        
        v.setAvailable(true);
        current_rents--;
        
        // Move from current to history
        currentBookings.remove(index);
        rentalHistory.add(b);
        System.out.println("Vehicle returned successfully.");
    }
    
    // Keep old method if needed, but update logic
    public void returnVehicle(Vehicle v) {
        v.setAvailable(true);
        current_rents--;
        // Logic to remove from list is harder without specific booking object
    }
}