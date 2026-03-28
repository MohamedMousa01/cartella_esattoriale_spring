package com.prova.cartellaesattoriale.service.cartellaEsattoriale;

import com.prova.cartellaesattoriale.dto.CartellaEsattorialeDTO;
import com.prova.cartellaesattoriale.dto.ReportDTO;
import com.prova.cartellaesattoriale.model.CartellaEsattoriale;

import java.util.List;

public interface CartellaEsattorialeService {

    List<CartellaEsattoriale> listAllElements(boolean eager);

    CartellaEsattoriale caricaSingoloElemento(Long id);

    CartellaEsattoriale caricaSingoloElementoEager(Long id);

    CartellaEsattoriale aggiorna(CartellaEsattoriale cartellaInstance);

   CartellaEsattoriale inserisciNuovo(CartellaEsattoriale cartellaInstance);

    void rimuovi(Long idToRemove);

    List<CartellaEsattoriale> findByExample(CartellaEsattoriale example);

    ReportDTO getReportTotali();
}
