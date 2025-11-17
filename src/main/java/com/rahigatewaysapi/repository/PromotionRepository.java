package com.rahigatewaysapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rahigatewaysapi.entity.Promotion;


@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Integer> {}
