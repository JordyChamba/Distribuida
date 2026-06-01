package com.programacion.distribuida.customers.repo;

import com.programacion.distribuida.customers.db.LineItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LineItemRepository extends JpaRepository<LineItem, Integer> {
}