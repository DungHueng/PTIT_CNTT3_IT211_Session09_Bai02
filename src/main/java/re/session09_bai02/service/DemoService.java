package re.session09_bai02.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {

    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public String applyDiscount(String userId, String code) {
        if ("VIP".equals(code)) {
            logger.info("Áp dụng thành công cho user: {}", userId);
            return "Áp dụng thành công cho user " + userId;
        } else if ("EXPIRED".equals(code)) {
            logger.warn("Mã giảm giá đã hết hạn: {}", code);
            return "Mã giảm giá đã hết hạn!";
        } else {
            logger.error("Lỗi mất kết nối DB khi check mã: {}", code);
            return "Lỗi hệ thống khi áp dụng mã!";
        }
    }
}

