package hnk24cntt1_nguyenthachung.Repository;

import hnk24cntt1_nguyenthachung.Model.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.List;

@Repository
public abstract class TransactionRepository implements JpaRepository<TransactionHistory, Long> {
    Page<TransactionHistory> findByWalletId(Long walletId, Pageable pageable) {
        return null;
    }

    @Query("SELECT t FROM TransactionHistory t WHERE t.amount > :minAMOUNT")
    List<TransactionHistory> findLargeTransactions(double minAmount) {
        return null;
    }
}
