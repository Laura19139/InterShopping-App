package com.example.intershopping;

import java.util.Arrays;
import java.util.List;

public class ProductRepository {
    public static List<Product> getMockProducts() {
        return Arrays.asList(
            new Product(1, "Leche Entera", 18900.0, 24, "Lácteos"),
            new Product(2, "Yogur Natural", 14500.0, 36, "Lácteos"),
            new Product(3, "Queso Fresco", 32400.0, 18, "Lácteos"),
            new Product(4, "Pan Integral", 21200.0, 42, "Panadería"),
            new Product(5, "Croissant", 12800.0, 48, "Panadería"),
            new Product(6, "Manzana Roja", 9500.0, 80, "Frutas"),
            new Product(7, "Plátano", 8700.0, 65, "Frutas"),
            new Product(8, "Naranja", 10200.0, 58, "Frutas"),
            new Product(9, "Arroz Blanco", 26100.0, 31, "Abarrotes"),
            new Product(10, "Frijoles Negros", 23400.0, 29, "Abarrotes"),
            new Product(11, "Aceite de Oliva", 47900.0, 14, "Abarrotes"),
            new Product(12, "Pasta Rigatoni", 19300.0, 52, "Abarrotes"),
            new Product(13, "Jabón Líquido", 28600.0, 22, "Hogar"),
            new Product(14, "Detergente", 34800.0, 20, "Hogar"),
            new Product(15, "Papel Higiénico", 31100.0, 16, "Hogar"),
            new Product(16, "Galletas de Avena", 16900.0, 54, "Repostería"),
            new Product(17, "Brownie", 22500.0, 39, "Repostería"),
            new Product(18, "Agua Mineral", 11900.0, 71, "Bebidas"),
            new Product(19, "Refresco Cola", 15400.0, 62, "Bebidas"),
            new Product(20, "Jugo de Naranja", 17600.0, 48, "Bebidas")
        );
    }
}
