package shop;

// Ye class cart aur koi error (exception) ko sambhalti hai,
// aur picocontainer is ko step classes mein inject karta hai.
public class World {
    public Cart cart = new Cart();
    public RuntimeException caughtError = null;
}