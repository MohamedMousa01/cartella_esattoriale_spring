package com.prova.cartellaesattoriale.repository.cartellaEsattoriale;

import com.prova.cartellaesattoriale.model.CartellaEsattoriale;
import com.prova.cartellaesattoriale.model.Contribuente;
import com.prova.cartellaesattoriale.repository.storicoEvase.CostumStoricoEvaseRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface CartellaEsattorialeRepository extends CrudRepository<CartellaEsattoriale, Long>,
        JpaRepository<CartellaEsattoriale,Long>, PagingAndSortingRepository<CartellaEsattoriale, Long>, JpaSpecificationExecutor<CartellaEsattoriale>,
        CostumCartellaEsattorialeRepository {
}
