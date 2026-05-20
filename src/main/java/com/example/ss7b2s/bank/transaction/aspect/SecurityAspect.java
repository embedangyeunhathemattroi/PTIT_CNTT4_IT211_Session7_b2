package com.example.ss7b2s.bank.transaction.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {
    private final String currentUserRole ="VIP";
    //chặn luồng chạy hàm gốc trong @Before laf ném lỗi ngoại lệ, luồng code bị gãy tại throw ,
    //hàm gốc addProduct() sẽ bị hủy,ko chạy nx
    @Before("execution(* com.example.ss7b2s.bank.transaction.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        //lấy tên phương thức gốc bị quét
        String methodName =joinPoint.getSignature().getName();
        System.out.println("Security:[Tram Gac] đang kiểm tra quyền truy cập"+methodName);


        //nếu quyền user ko ph quyền admin
        if(!"ADMIN".equals(currentUserRole)){
            System.out.println("Security :Bị từ chối ,User mang quyền [" +currentUserRole+"] ko dc phep vao");
            throw new RuntimeException("Access Denied: Bạn cần quyền ADMIN để thực thi phương thức " + methodName);
        }
        }

    }

