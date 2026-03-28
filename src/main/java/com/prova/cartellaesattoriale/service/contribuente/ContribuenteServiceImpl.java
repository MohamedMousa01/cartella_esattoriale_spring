package com.prova.cartellaesattoriale.service.contribuente;

import com.prova.cartellaesattoriale.dto.ContribuenteDTO;
import com.prova.cartellaesattoriale.model.CartellaEsattoriale;
import com.prova.cartellaesattoriale.model.Contribuente;
import com.prova.cartellaesattoriale.model.StatoCartella;
import com.prova.cartellaesattoriale.repository.cartellaEsattoriale.CartellaEsattorialeRepository;
import com.prova.cartellaesattoriale.repository.contribuente.ContribuenteRepository;
import com.prova.cartellaesattoriale.web.api.exception.CartellaNotFoundException;
import com.prova.cartellaesattoriale.web.api.exception.ContribuenteNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContribuenteServiceImpl implements ContribuenteService{

    @Autowired
    ContribuenteRepository repository;

    public List<Contribuente> listAllElements(boolean eager){
        if (eager)
            return  repository.findAllEager();

        return  repository.findAll();
    }

    @Transactional
    public Contribuente inserisciNuovo(Contribuente contribuenteInstance){
        return repository.save(contribuenteInstance);
    }

    @Transactional
    public Contribuente caricaSingoloElemento(Long id){
        return repository.findById(id).orElse(null);
    }

    public Contribuente caricaSingoloElementoEager(Long id){
        return repository.findSingleEager(id);
    }

    @Transactional
    public Contribuente aggiorna(Contribuente contribuenteInstance){
        return repository.save(contribuenteInstance);
    }

    @Transactional
    public void rimuovi(Long idToRemove) {
        repository.findById(idToRemove)
                .orElseThrow(() -> new ContribuenteNotFoundException("Film not found con id: " + idToRemove));
        repository.deleteById(idToRemove);
    }

    @Transactional

    public List<ContribuenteDTO> verificaContenziosi() {
        List<Contribuente> tutti = repository.findAll();

        return tutti.stream().map(c -> {
            // 1. Trasformi normalmente il modello in DTO
            ContribuenteDTO dto = ContribuenteDTO.buildDTOFromModel(c, true);

            // 2. Verifichi se ha almeno una cartella in contenzioso
            boolean haContenzioso = c.getCartelle().stream()
                    .anyMatch(ca -> ca.getStato() == StatoCartella.IN_CONTENZIOSO);

            // 3. Se ce l'ha, setti TRUE. Se NON ce l'ha, lasci NULL (così sparisce dal JSON)
            if (haContenzioso) {
                dto.setDaAttenzionare(true);
            }

            return dto;
        }).collect(Collectors.toList());
    }




}
