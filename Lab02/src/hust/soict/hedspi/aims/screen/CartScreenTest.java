package hust.soict.hedspi.aims.screen;

import hust.soict.hedspi.Cart.Cart;
import hust.soict.hedspi.Media.Book;
import hust.soict.hedspi.Media.CompactDisc;
import hust.soict.hedspi.Media.DigitalVideoDisc;

import java.util.ArrayList;

public class CartScreenTest {
    public static void main(String[] args) {
        Cart cart = new Cart();

        DigitalVideoDisc diaDvd1 = new DigitalVideoDisc(1,"The Lion King", "Animation", "Roger Allers", 19.95f, 0);
        DigitalVideoDisc diaDvd2 = new DigitalVideoDisc(2,"Star Wars", "Science Fiction", "George Lucas", 24.95f, 124);
        Book sach1 = new Book("Wuthering Heights", 15.0f, new ArrayList<>());

        cart.addMedia(diaDvd1);
        cart.addMedia(diaDvd2);
        cart.addMedia(sach1);

        new CartScreen(cart);
    }
}