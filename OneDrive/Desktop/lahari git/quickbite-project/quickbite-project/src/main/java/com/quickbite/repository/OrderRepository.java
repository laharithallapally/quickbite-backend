package com.quickbite.repository;

import com.quickbite.dto.OrderRequest;
import com.quickbite.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {

}
