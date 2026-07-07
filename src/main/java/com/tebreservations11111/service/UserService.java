package com.tebreservations11111.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebreservations11111.domain.User;
import com.tebreservations11111.dto.UserDTO;
import com.tebreservations11111.dto.UserSearchDTO;
import com.tebreservations11111.dto.UserPageDTO;
import com.tebreservations11111.dto.UserConvertCriteriaDTO;
import com.tebreservations11111.service.GenericService;
import com.tebreservations11111.dto.common.RequestDTO;
import com.tebreservations11111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface UserService extends GenericService<User, Integer> {

	List<User> findAll();

	ResultDTO addUser(UserDTO userDTO, RequestDTO requestDTO);

	ResultDTO updateUser(UserDTO userDTO, RequestDTO requestDTO);

    Page<User> getAllUsers(Pageable pageable);

    Page<User> getAllUsers(Specification<User> spec, Pageable pageable);

	ResponseEntity<UserPageDTO> getUsers(UserSearchDTO userSearchDTO);
	
	List<UserDTO> convertUsersToUserDTOs(List<User> users, UserConvertCriteriaDTO convertCriteria);

	UserDTO getUserDTOById(Integer userId);



	
}
