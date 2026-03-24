package com.quickbite.repository;

import com.quickbite.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem,Long> {
    List<CartItem> findByCart_Id(Long cartId);

    void deleteAllByCartId(Long id);

    List<CartItem> findByCartId(Long id);
}
