package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class GameStoreService {

    //Denna list används för att sortera alla produkter i ordning
    //Jag använde list här för jag vill kunna se och hantera alla produkter i sin ordning
    private final List<Product> allProducts = new ArrayList<>();

    //Denna list används för att sortera alla beställningar som har gjorts i ordning
    //List användes här för att dubbletter tillåts i list, vilket gör så vi kan spara flera beställningar från kunden
    private final List<Order> allOrders = new ArrayList<>();

    //Jag använder mig av map för kunna koppla ihopa alla kunder med deras beställningar
    //För att sortera och kunna hitta kunden så används en nyckel och ett värde, vilket är namn och beställningen
    private final Map<String, List<Order>> customerHistory = new HashMap<>();

    //Jag använder mig av set för att kunna skapa kategorier
    //Det tar bort dubbletter och har bara ett par värden vilket göra varje värde unik, vilket funkar perfekt som en kategori
    private final Set<String> productCategories = new HashSet<>();

    public void addProdukt(Product product) {
        allProducts.add(product);
        productCategories.add(product.getKategori());
        System.out.println("[INFO] Produkt tillagd: " + product.getNamn());
    }

    public void addOrder(Order order) throws EmptyOrderException {
        if (order.getProducts().isEmpty()) {
            throw new EmptyOrderException("Ordern får inte vara tom!");
        }

        allOrders.add(order);
        customerHistory.computeIfAbsent(order.getCustomerName(), k -> new ArrayList<>()).add(order);
        System.out.println("[INFO] Order tillagd: " + order);
    }

    public List<Product> getProduktKategori(String category) {
        return allProducts.stream()
                .filter(p -> p.getKategori().equalsIgnoreCase(category))
                .sorted(Comparator.comparingDouble(Product::getPris))
                .collect(Collectors.toList());
    }

    public double getTotaltSlösat(String name) throws ProductNotFoundException {
        List<Order> orders = customerHistory.get(name);
        if (orders == null || orders.isEmpty()) {
            throw new ProductNotFoundException("Ingen order hittades för kund: " + name);
        }

        return orders.stream()
                .flatMap(order -> order.getProducts().stream())
                .mapToDouble(Product::getPris)
                .sum();
    }

    public List<String> getToppTre() {
        return allOrders.stream()
                .flatMap(order -> order.getProducts().stream())
                .collect(Collectors.groupingBy(Product::getNamn, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(allProducts);
    }

    public Set<String> getAllCategories() {
        return productCategories;
    }
}
