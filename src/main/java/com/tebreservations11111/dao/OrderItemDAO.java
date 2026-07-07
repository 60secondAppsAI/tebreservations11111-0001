package com.tebreservations11111.dao;

import java.util.List;
import java.util.Date;

import com.tebreservations11111.dao.GenericDAO;
import com.tebreservations11111.domain.OrderItem;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface OrderItemDAO extends GenericDAO<OrderItem, Integer> {
  
	List<OrderItem> findAll();
	


}

