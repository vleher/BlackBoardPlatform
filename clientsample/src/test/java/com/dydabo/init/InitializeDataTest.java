/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dydabo.init;

import com.dydabo.blackbox.BlackBox;
import com.dydabo.blackbox.BlackBoxException;
import com.dydabo.blackbox.BlackBoxFactory;
import com.dydabo.dydabosample.beans.Product;
import com.dydabo.dydabosample.beans.User;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 *
 * @author viswadas leher <vleher@gmail.com>
 */
public class InitializeDataTest {

    private final BlackBox blackBox;

    private Random random = new Random();
    private List<String> productNames = Arrays.asList("Rice Cooker", "Television", "Computer", "Ford Car", "Toyota Truck",
            "Moving Cart", "lumber", "windows", "appliances", "storage", " Beautiful Baldwin Piano");
    private List<String> imageLinks = Arrays.asList("https://www.cpsc.gov/s3fs-public/Recall.2014.14270.AmTRAN_JVC%2520TV_LARGE.jpg",
            "http://i.ebayimg.com/00/$(KGrHqJHJFEFI6Ye0YGuBSQFuhCw(Q~~_32.JPG",
            "https://s-media-cache-ak0.pinimg.com/originals/08/4d/1d/084d1d8e04b6ba0b75d46306b8df8ee8.jpg",
            "http://www.rnib.org.uk/sites/default/files/tv-blurry-remote-control.jpg",
            "http://cdn.images.express.co.uk/img/dynamic/109/590x/Telly-TV-Television-day-734305.jpg"
    );

    public InitializeDataTest() throws IOException {
        this.blackBox = BlackBoxFactory.getDatabase(BlackBoxFactory.REDIS);
    }

    private void generateProducts(int count) throws BlackBoxException {
        for (int i = 0; i < count; i++) {
            Product p = new Product();
            p.setProductName(productNames.get(random.nextInt(10000) % productNames.size()) + " #" + random.nextInt(10000));
            p.setProductTitle("Dummy Title for the product ....");
            p.setPrice(random.nextDouble() * 100);
            p.setImageURL(imageLinks.get(random.nextInt(10000) % imageLinks.size()));

            p.addSeller(new User("User #" + random.nextInt(count * 20), "user@gmail.com"));
            p.addSeller(new User("User #" + random.nextInt(count * 20), "user@gmail.com"));

            p.addCustomPrices("xxx", random.nextDouble() * 100);
            p.addCustomPrices("yyy", random.nextDouble() * 100);

            blackBox.update(p);
        }
    }

    @Test
    public void initializeData() throws BlackBoxException {
        List<Product> prods = blackBox.search(new Product());
        for (Product prod : prods) {
            if (random.nextInt() % 10 <= 0) {
                blackBox.delete(prod);
            }
        }
        generateProducts(random.nextInt(8756) % 23);
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @BeforeMethod
    public void setUpMethod() throws Exception {
    }

    @AfterMethod
    public void tearDownMethod() throws Exception {
    }
}
