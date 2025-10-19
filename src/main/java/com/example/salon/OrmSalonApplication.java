package com.example.salon;

import com.example.salon.entity.Product;
import com.example.salon.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OrmSalonApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrmSalonApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(ProductRepository repo) {
        return args -> {
            System.out.println("\nSalon ORM demo\n");

            if (repo.count() == 0) {
                repo.save(new Product("Dầu gội phục hồi", "Shampoo", 12.50, true));
                repo.save(new Product("Kem ủ tóc", "Treatment", 18.00, true));
                repo.save(new Product("Tinh dầu dưỡng", "Serum", 25.00, true));
                repo.save(new Product("Sáp vuốt tóc", "Styling", 9.90, true));
                repo.save(new Product("Máy sấy tóc mini", "Device", 35.00, false));
                repo.save(new Product("Thuốc uốn tóc", "Chemical", 40.00, false));
                repo.save(new Product("Nước rửa tay khô", "Hygiene", 5.50, true));
                repo.save(new Product("Mũ trùm tóc", "Accessory", 2.00, true));
                repo.save(new Product("Máy kẹp tóc", "Device", 49.00, false));
            }

            System.out.println("\n 1. findByName('Kem ủ tóc')");
            repo.findByName("Kem ủ tóc").forEach(System.out::println);

            System.out.println("\n 2. findByCategory('Device')");
            repo.findByCategory("Device").forEach(System.out::println);

            System.out.println("\n 3. findByNameContainingIgnoreCase('tóc')");
            repo.findByNameContainingIgnoreCase("tóc").forEach(System.out::println);

            System.out.println("\n 4. findByPriceBetween(10, 30)");
            repo.findByPriceBetween(10.0, 30.0).forEach(System.out::println);

            System.out.println("\n 5. findByPriceGreaterThanEqual(35)");
            repo.findByPriceGreaterThanEqual(35.0).forEach(System.out::println);

            System.out.println("\n 6. findByNameStartingWith('M')");
            repo.findByNameStartingWith("M").forEach(System.out::println);

            System.out.println("\n 7. findByNameEndingWith('mini')");
            repo.findByNameEndingWith("mini").forEach(System.out::println);

            System.out.println("\n 8. findAllByOrderByNameAsc()");
            repo.findAllByOrderByNameAsc().forEach(System.out::println);

            System.out.println("\n 9. findTop5ByOrderByPriceDesc()");
            repo.findTop5ByOrderByPriceDesc().forEach(System.out::println);

            System.out.println("\n 10. findTop3ByOrderByPriceAsc()");
            repo.findTop3ByOrderByPriceAsc().forEach(System.out::println);

            System.out.println("\n 11. findByPriceLessThanEqual(10)");
            repo.findByPriceLessThanEqual(10.0).forEach(System.out::println);

            System.out.println("\n 12. findAllByOrderByPriceDesc()");
            repo.findAllByOrderByPriceDesc().forEach(System.out::println);

            System.out.println("\n 13. findByNameIsNotNull()");
            repo.findByNameIsNotNull().forEach(System.out::println);

            System.out.println("\n 14. findByCategoryAndInStockTrue('Device')");
            repo.findByCategoryAndInStockTrue("Device").forEach(System.out::println);

            System.out.println("\n 15. findByCategoryIgnoreCase('device')");
            repo.findByCategoryIgnoreCase("device").forEach(System.out::println);

            System.out.println("\n 16. findExpensiveProductsOrdered(20)");
            repo.findExpensiveProductsOrdered(20.0).forEach(System.out::println);

            System.out.println("\n 17. countAllProducts()");
            System.out.println("Tổng số sản phẩm: " + repo.countAllProducts());

            System.out.println("\n 18. findTop5ExpensiveProductsNative()");
            repo.findTop5ExpensiveProductsNative().forEach(System.out::println);

            System.out.println("\n 19. findByNamePartNative('máy')");
            repo.findByNamePartNative("máy").forEach(System.out::println);

            System.out.println("\n 20. countByPriceGreaterThan(30)");
            System.out.println("Số SP giá > 30: " + repo.countByPriceGreaterThan(30.0));
        };
    }
}


