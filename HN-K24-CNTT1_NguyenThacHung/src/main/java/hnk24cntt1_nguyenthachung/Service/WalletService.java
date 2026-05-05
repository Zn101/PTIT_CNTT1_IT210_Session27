package hnk24cntt1_nguyenthachung.Service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class WalletService {
    @Transactional()
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {
    }

    @Transactional()
    public void saveSystemLog(String message) {
        System.out.println(message);
    }
}
