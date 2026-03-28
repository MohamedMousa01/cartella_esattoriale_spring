package com.prova.cartellaesattoriale.repository.storicoEvase;

import com.prova.cartellaesattoriale.model.Contribuente;
import com.prova.cartellaesattoriale.model.StoricoEvase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface StoricoEvaseRepository extends CrudRepository<StoricoEvase, Long>,
        JpaRepository<StoricoEvase,Long>, PagingAndSortingRepository<StoricoEvase, Long>, JpaSpecificationExecutor<StoricoEvase>,
        CostumStoricoEvaseRepository{



}
