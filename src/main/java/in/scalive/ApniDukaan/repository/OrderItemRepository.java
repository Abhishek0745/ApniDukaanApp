package in.scalive.ApniDukaan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.scalive.ApniDukaan.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long>{

}
