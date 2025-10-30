package org.example;

import org.example.controller.ProductController;
import static spark.Spark.*;

public class App {
    public static void main(String[] args) {
        port(8080);
        staticFiles.location("/public");

        get("/", ProductController::getAllProducts);
        get("/new", ProductController::newProductForm);
        post("/new", ProductController::createProduct);
        get("/edit/:id", ProductController::editProductForm);
        post("/edit/:id", ProductController::updateProduct);
        get("/delete/:id", ProductController::deleteProduct);
    }

    public static void stop() {
        spark.Spark.stop();
        spark.Spark.awaitStop();
    }
}
