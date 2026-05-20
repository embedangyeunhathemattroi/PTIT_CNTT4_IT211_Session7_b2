package com.example.ss7b2s;
import com.example.ss7b2s.bank.transaction.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Ss7b2sApplication {

    public static void main(String[] args) {
        SpringApplication.run(Ss7b2sApplication.class, args);
    }

    @Bean
    public CommandLineRunner runTest( ProductService productService) {
        return args -> {
            System.out.println("\n--- BẮT ĐẦU THỬ NGHIỆM BÀI 2 (BẢO MẬT) ---");
            try {
                // Thử thêm sản phẩm khi tài khoản hiện tại đang là VIP (Không phải ADMIN)
                productService.addProduct("Laptop Dell XPS", 40000000.0);
            } catch (Exception e) {
                // Log này chứng minh lỗi đã được văng ra thành công từ khía cạnh Aspect bảo mật
                System.out.println("CONSOLE-TEST: [THÀNH CÔNG] Đã chặn đứng hành vi trái phép!");
                System.out.println("CONSOLE-TEST: Chi tiết ngoại lệ bắt được từ Aspect -> " + e.getMessage());
            }
        };
    }
}
