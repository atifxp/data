package org.example.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class User {
    List<Product> products;

    User(List<Product> products) {
        this.products = products;
    }
}

class Product {
    int number;

    Product(int number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return String.valueOf(number);
    }
}

public class FlatMap {

    public static void main(String[] args) {

        // Products for User 1
        List<Product> user1Products = new ArrayList<>();
        user1Products.add(new Product(10));
        user1Products.add(new Product(20));

        // Products for User 2
        List<Product> user2Products = new ArrayList<>();
        user2Products.add(new Product(30));
        user2Products.add(new Product(40));
        user2Products.add(new Product(50));

        // Users
        List<User> users = new ArrayList<>();
        users.add(new User(user1Products));
        users.add(new User(user2Products));

        // Print data WITHOUT map or flatMap
//        for (User user : users) {
//            for (Product product : user.products) {
//                System.out.println(product.number);
//            }
//        }

        Stream<Stream<Product>> products=users.stream().map((user)->user.products.stream());
        System.out.println(products.collect(Collectors.toList()));

        Stream<Product> productStream = users.stream().flatMap(user -> user.products.stream());
        System.out.println(productStream.collect(Collectors.toList()));
    }
}
