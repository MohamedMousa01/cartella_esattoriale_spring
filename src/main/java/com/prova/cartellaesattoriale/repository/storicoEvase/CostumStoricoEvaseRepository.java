package com.prova.cartellaesattoriale.repository.storicoEvase;

import com.prova.cartellaesattoriale.model.CartellaEsattoriale;
import com.prova.cartellaesattoriale.model.StoricoEvase;

import java.util.List;

public interface CostumStoricoEvaseRepository {

    List<StoricoEvase> findByExample(StoricoEvase example);
}
