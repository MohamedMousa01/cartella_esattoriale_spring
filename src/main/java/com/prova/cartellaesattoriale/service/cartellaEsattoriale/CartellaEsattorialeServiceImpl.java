package com.prova.cartellaesattoriale.service.cartellaEsattoriale;

import com.prova.cartellaesattoriale.dto.ReportDTO;
import com.prova.cartellaesattoriale.model.CartellaEsattoriale;
import com.prova.cartellaesattoriale.repository.cartellaEsattoriale.CartellaEsattorialeRepository;
import com.prova.cartellaesattoriale.web.api.exception.CartellaNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CartellaEsattorialeServiceImpl implements CartellaEsattorialeService{

    @Autowired
    CartellaEsattorialeRepository repository;

    public List<CartellaEsattoriale> listAllElements(boolean eager) {
        if (eager)
            return  repository.findAllCartellaEager();

        return  repository.findAll();
    }


    public CartellaEsattoriale caricaSingoloElemento(Long id) {
        return repository.findById(id).orElse(null);
    }

    public CartellaEsattoriale caricaSingoloElementoEager(Long id){
        return repository.findSingleEager(id);
    }

    @Transactional
    public CartellaEsattoriale inserisciNuovo(CartellaEsattoriale cartellaInstance){
            return repository.save(cartellaInstance);
    }

    @Transactional
    public CartellaEsattoriale aggiorna(CartellaEsattoriale cartellaInstance){
            return repository.save(cartellaInstance);
    }

    @Transactional
    public void rimuovi(Long idToRemove) {
        repository.findById(idToRemove)
                .orElseThrow(() -> new CartellaNotFoundException("Film not found con id: " + idToRemove));
        repository.deleteById(idToRemove);
    }

    public List<CartellaEsattoriale> findByExample(CartellaEsattoriale example) {

        return repository.findByExample(example);
    }

    public ReportDTO getReportTotali() {
        BigDecimal totale = repository.sumTutteLeCartelle();
        BigDecimal concluso = repository.sumConcluseEPagate();
        BigDecimal contenzioso = repository.sumInContenzioso();

        return new ReportDTO(totale, concluso, contenzioso);
    }

}


