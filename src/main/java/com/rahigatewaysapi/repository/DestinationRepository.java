package com.rahigatewaysapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rahigatewaysapi.entity.Destination;


@Repository
public interface DestinationRepository extends JpaRepository<Destination, Integer> {}
