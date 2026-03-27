package com.prova.cartellaesattoriale.repository.contribuente;

import com.prova.cartellaesattoriale.model.Contribuente;
import com.prova.cartellaesattoriale.model.StoricoEvase;
import com.prova.cartellaesattoriale.repository.storicoEvase.CostumStoricoEvaseRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface ContribuenteRepository extends CrudRepository<Contribuente, Long>,
        JpaRepository<Contribuente,Long>, PagingAndSortingRepository<Contribuente, Long>, JpaSpecificationExecutor<Contribuente>,
        CostumContribuenteRepository {


}
