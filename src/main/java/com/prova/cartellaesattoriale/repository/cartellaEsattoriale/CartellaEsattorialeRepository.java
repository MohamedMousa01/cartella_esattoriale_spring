package com.prova.cartellaesattoriale.repository.cartellaEsattoriale;

import com.prova.cartellaesattoriale.model.CartellaEsattoriale;
import com.prova.cartellaesattoriale.model.Contribuente;
import com.prova.cartellaesattoriale.repository.storicoEvase.CostumStoricoEvaseRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.math.BigDecimal;
import java.util.List;

public interface CartellaEsattorialeRepository extends CrudRepository<CartellaEsattoriale, Long>,
        JpaRepository<CartellaEsattoriale,Long>, PagingAndSortingRepository<CartellaEsattoriale, Long>, JpaSpecificationExecutor<CartellaEsattoriale>,
        CostumCartellaEsattorialeRepository {

    @Query("select ce from CartellaEsattoriale ce left join fetch ce.contribuente ")
    List<CartellaEsattoriale> findAllCartellaEager();

    @Query("select ce from CartellaEsattoriale ce left join fetch ce.contribuente where ce.id = ?1")
    CartellaEsattoriale findSingleEager(Long id);

    @Query("SELECT SUM(c.importo) FROM CartellaEsattoriale c")
    BigDecimal sumTutteLeCartelle();

    @Query("SELECT SUM(c.importo) FROM CartellaEsattoriale c WHERE c.stato = 'CONCLUSA'")
    BigDecimal sumConcluseEPagate();

    @Query("SELECT SUM(c.importo) FROM CartellaEsattoriale c WHERE c.stato = 'IN_CONTENZIOSO'")
    BigDecimal sumInContenzioso();
}
