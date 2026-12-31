package com.renato.fraude_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.renato.fraude_api.model.TransactionAnalysis;

public interface TransactionAnalysisRepository extends JpaRepository<TransactionAnalysis, Long> {

}
