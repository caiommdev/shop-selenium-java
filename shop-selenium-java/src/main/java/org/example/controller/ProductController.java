package org.example.controller;

import org.example.model.Product;
import spark.Request;
import spark.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ProductController {
    private static List<Product> products = new ArrayList<>();
    private static AtomicInteger idCounter = new AtomicInteger();

    public static String getAllProducts(Request req, Response res) {
        StringBuilder sb = new StringBuilder();
        sb.append("<h1>Product List</h1>");
        sb.append("<a href='/new'>Add New Product</a>");
        sb.append("<table border='1'><tr><th>ID</th><th>Name</th><th>Price</th><th>Actions</th></tr>");
        for (Product product : products) {
            sb.append("<tr><td>").append(product.getId()).append("</td><td>").append(product.getName()).append("</td><td>").append(product.getPrice()).append("</td>");
            sb.append("<td><a href='/edit/").append(product.getId()).append("'>Edit</a> | <a href='/delete/").append(product.getId()).append("'>Delete</a></td></tr>");
        }
        sb.append("</table>");
        return sb.toString();
    }

    public static String newProductForm(Request req, Response res) {
        return "<h1>New Product</h1>" +
                "<form action='/new' method='post'>" +
                "Name: <input type='text' name='name'><br>" +
                "Price: <input type='text' name='price'><br>" +
                "<button type='submit'>Add Product</button>" +
                "</form>";
    }

    public static String createProduct(Request req, Response res) {
        String name = req.queryParams("name");
        double price = Double.parseDouble(req.queryParams("price"));
        int id = idCounter.incrementAndGet();
        products.add(new Product(id, name, price));
        res.redirect("/");
        return "";
    }

    public static String editProductForm(Request req, Response res) {
        int id = Integer.parseInt(req.params(":id"));
        Product product = products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
        if (product != null) {
            return "<h1>Edit Product</h1>" +
                    "<form action='/edit/" + id + "' method='post'>" +
                    "Name: <input type='text' name='name' value='" + product.getName() + "'><br>" +
                    "Price: <input type='text' name='price' value='" + product.getPrice() + "'><br>" +
                    "<button type='submit'>Update Product</button>" +
                    "</form>";
        } else {
            res.status(404);
            return "Product not found";
        }
    }

    public static String updateProduct(Request req, Response res) {
        int id = Integer.parseInt(req.params(":id"));
        String name = req.queryParams("name");
        double price = Double.parseDouble(req.queryParams("price"));
        Product product = products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
        if (product != null) {
            product.setName(name);
            product.setPrice(price);
        }
        res.redirect("/");
        return "";
    }

    public static String deleteProduct(Request req, Response res) {
        int id = Integer.parseInt(req.params(":id"));
        products.removeIf(p -> p.getId() == id);
        res.redirect("/");
        return "";
    }
}

