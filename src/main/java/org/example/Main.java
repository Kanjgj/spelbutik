package org.example;

import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        GameStoreService store = new GameStoreService();

        //Produkterna läggs till i butiken
        store.addProdukt(new Product(1, "PlayStation 5", "Konsol", 5999));
        store.addProdukt(new Product(2, "DualSense Controller", "Tillbehör", 799));
        store.addProdukt(new Product(3, "Ghost of Yōtei", "pel", 699));
        store.addProdukt(new Product(4, "Xbox Series X", "Konsol", 5799));
        store.addProdukt(new Product(5, "Xbox Series S", "Konsol", 3799));
        store.addProdukt(new Product(6, "Halo Infinite", "Spel", 599));
        store.addProdukt(new Product(7, "Nintendo Switch 2", "Konsol", 4999));
        store.addProdukt(new Product(8, "Donkey Kong Bananza", "Spel", 549));

        //Här skapas beställningarna
        try {
            store.addOrder(new Order(1, "Alice", Arrays.asList(
                    store.getAllProducts().get(0), // PS5
                    store.getAllProducts().get(2), // Ghost of Yōtei
                    store.getAllProducts().get(1)  // DualSense
            )));

            store.addOrder(new Order(2, "Bob", Arrays.asList(
                    store.getAllProducts().get(3), // Xbox X
                    store.getAllProducts().get(5)  // Halo Infinite
            )));

            store.addOrder(new Order(3, "Clara", Arrays.asList(
                    store.getAllProducts().get(7), // Donkey Kong
                    store.getAllProducts().get(6)  // Switch 2
            )));
        } catch (EmptyOrderException e) {
            log.error(e.getMessage());
        }

        System.out.println("\n Alla spel (kategori: Spel, sorterade efter pris):");
        store.getProduktKategori("Spel").forEach(System.out::println);

        //Dessa 3 try/catch och sout skriver ut hur mycket personerna har spenderat
        try {
            System.out.println("\n Totalt spenderat av Alice: " +
                    store.getTotaltSlösat("Alice") + " kr");
        } catch (ProductNotFoundException e) {
            log.error(e.getMessage());
        }

        try {
            System.out.println("\n Totalt spenderat av Bob: " +
                    store.getTotaltSlösat("Bob") + " kr");
        } catch (ProductNotFoundException e) {
            log.error(e.getMessage());
        }

        try {
            System.out.println("\n Totalt spenderat av Clara: " +
                    store.getTotaltSlösat("Clara") + " kr");
        } catch (ProductNotFoundException e) {
            log.error(e.getMessage());
        }


        System.out.println("\n Topp 3 mest köpta produkter:");
        store.getToppTre().forEach(System.out::println);

        //Här skrivs dem unika kategorierna med hjälp av set
        System.out.println("\n Alla unika produktkategorier i butiken:");
        store.getAllCategories().forEach(System.out::println);
    }
}
