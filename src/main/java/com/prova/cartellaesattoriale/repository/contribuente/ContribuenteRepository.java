package com.prova.cartellaesattoriale.repository.contribuente;


import com.prova.cartellaesattoriale.model.CartellaEsattoriale;
import com.prova.cartellaesattoriale.model.Contribuente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

public interface ContribuenteRepository extends CrudRepository<Contribuente, Long>,
        JpaRepository<Contribuente,Long>, PagingAndSortingRepository<Contribuente, Long>, JpaSpecificationExecutor<Contribuente>,
        CostumContribuenteRepository {

    @Query("select c from Contribuente c left join fetch c.cartelle ")
    List<Contribuente> findAllEager();

    @Query("select c from Contribuente c left join fetch c.cartelle where c.id = ?1")
    Contribuente findSingleEager(Long id);

    @Query("select distinct c from Contribuente c join c.cartelle ca where ca.stato = 'IN_CONTENZIOSO'")
    List<Contribuente> findAllContenzienti();



}
