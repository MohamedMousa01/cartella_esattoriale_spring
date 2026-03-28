package com.prova.cartellaesattoriale.service.storicoEvase;

import com.prova.cartellaesattoriale.model.CartellaEsattoriale;
import com.prova.cartellaesattoriale.model.StoricoEvase;

import java.util.List;

public interface StoricoEvaseService {

    StoricoEvase inserisciNuovo(StoricoEvase cartellaInstance);

    List<StoricoEvase> findByExample(StoricoEvase example);

}
