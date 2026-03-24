package com.quickbite.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemRequest {

        private Long orderId;
        private Long foodItemId;
        private Integer quantity;

        public Long getFoodItemId() {
                return foodItemId;
        }

        public void setFoodItemId(Long foodItemId) {
                this.foodItemId = foodItemId;
        }

        public Long getOrderId() {
                return orderId;
        }

        public void setOrderId(Long orderId) {
                this.orderId = orderId;
        }

        public Integer getQuantity() {
                return quantity;
        }

        public void setQuantity(Integer quantity) {
                this.quantity = quantity;
        }
}
