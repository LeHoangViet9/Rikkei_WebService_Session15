package com.example.session15.repository;

import com.example.session15.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;


@Repository
public interface OrderRepository extends JpaRepository<Order,Long>{
    List<Order> findByUserId(Long userId);

    @Query("SELECT COUNT(o) > 0 FROM Order o JOIN o.items i WHERE o.user.id = :userId AND i.product.id = :productId AND o.status = 'COMPLETED'")
    boolean existsByUserIdAndProductId(Long userId, Long productId);

    @Query("SELECT SUM(o.totalMoney) FROM Order o WHERE FUNCTION('MONTH', o.createdDate) = :month " +
            "AND FUNCTION('YEAR', o.createdDate) = :year AND o.status = 'COMPLETED'")
    BigDecimal getRevenueByMonth(int month, int year);

    @Query("SELECT SUM(o.totalMoney) FROM Order o WHERE FUNCTION('YEAR', o.createdDate) = :year " +
            "AND o.status = 'COMPLETED'")
    BigDecimal getRevenueByYear(int year);

    @Query("SELECT COUNT(o) FROM Order o WHERE FUNCTION('MONTH', o.createdDate) = :month AND o.status = 'COMPLETED'")
    Long countOrdersByMonth(int month, int year);
}
