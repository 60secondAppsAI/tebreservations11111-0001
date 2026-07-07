package com.tebreservations11111.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebreservations11111.domain.FavoriteSeller;
import com.tebreservations11111.dto.FavoriteSellerDTO;
import com.tebreservations11111.dto.FavoriteSellerSearchDTO;
import com.tebreservations11111.dto.FavoriteSellerPageDTO;
import com.tebreservations11111.dto.FavoriteSellerConvertCriteriaDTO;
import com.tebreservations11111.service.GenericService;
import com.tebreservations11111.dto.common.RequestDTO;
import com.tebreservations11111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FavoriteSellerService extends GenericService<FavoriteSeller, Integer> {

	List<FavoriteSeller> findAll();

	ResultDTO addFavoriteSeller(FavoriteSellerDTO favoriteSellerDTO, RequestDTO requestDTO);

	ResultDTO updateFavoriteSeller(FavoriteSellerDTO favoriteSellerDTO, RequestDTO requestDTO);

    Page<FavoriteSeller> getAllFavoriteSellers(Pageable pageable);

    Page<FavoriteSeller> getAllFavoriteSellers(Specification<FavoriteSeller> spec, Pageable pageable);

	ResponseEntity<FavoriteSellerPageDTO> getFavoriteSellers(FavoriteSellerSearchDTO favoriteSellerSearchDTO);
	
	List<FavoriteSellerDTO> convertFavoriteSellersToFavoriteSellerDTOs(List<FavoriteSeller> favoriteSellers, FavoriteSellerConvertCriteriaDTO convertCriteria);

	FavoriteSellerDTO getFavoriteSellerDTOById(Integer favoriteSellerId);



	
}
