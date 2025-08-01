package ex1;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        Product product = new Product.Builder()
                .id(1)
                .name("test")
                .price(BigDecimal.valueOf(4.33))
                .color("red")
                .build();

        Product product1 = new Product.Builder()
                .id(2)
                .name("test2")
                .build();

        System.out.println(product1);
        System.out.println(product);

        UserDetails userDetails = UserDetails.builder()
                .username("test")
                .password("test12")
                .build();

        System.out.println(userDetails);

        Student student = Student.builder()
                .build();
        System.out.println(student);

        Student student1 = Student.builder()
                .id(1)
                .firstName("alo")
                .lastName("da")
                .build();
        System.out.println(student1);
    }
}
