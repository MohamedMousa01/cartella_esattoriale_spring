package com.prova.cartellaesattoriale.web.api;

import com.prova.cartellaesattoriale.dto.CartellaEsattorialeDTO;
import com.prova.cartellaesattoriale.dto.ContribuenteDTO;
import com.prova.cartellaesattoriale.model.CartellaEsattoriale;
import com.prova.cartellaesattoriale.model.Contribuente;
import com.prova.cartellaesattoriale.service.cartellaEsattoriale.CartellaEsattorialeService;
import com.prova.cartellaesattoriale.service.contribuente.ContribuenteService;
import com.prova.cartellaesattoriale.web.api.exception.CartellaNotFoundException;
import com.prova.cartellaesattoriale.web.api.exception.ContribuenteNotFoundException;
import com.prova.cartellaesattoriale.web.api.exception.IdNotNullForInsertException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/contribuente")
public class ContribuenteController {

    @Autowired
    private ContribuenteService contribuenteService;

    @GetMapping
    public List<ContribuenteDTO> getAll(){
        return ContribuenteDTO.createListFromModelList(contribuenteService.listAllElements(true), true);
    }

    @PostMapping
    public ContribuenteDTO createNew(@Valid @RequestBody ContribuenteDTO contribuenteInput) {

        if (contribuenteInput.getId() != null)
            throw new IdNotNullForInsertException("Non è ammesso fornire un id per la creazione");

        Contribuente contribuenteInserito = contribuenteService.inserisciNuovo(contribuenteInput.buildModel());
        return ContribuenteDTO.buildDTOFromModel(contribuenteInserito, false);
    }


    @PutMapping("/{id}")
    public ContribuenteDTO update(@Valid @RequestBody ContribuenteDTO contribuenteDTO, @PathVariable(required = true) Long id) {

        Contribuente cartella = contribuenteService.caricaSingoloElemento(id);
        if(cartella == null)
            throw new CartellaNotFoundException("Film not found con id: " + id);

        contribuenteDTO.setId(id);
        Contribuente contribuente = contribuenteService.aggiorna(contribuenteDTO.buildModel());
        return ContribuenteDTO.buildDTOFromModel(contribuente,false);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable(required = true) Long id) {
        contribuenteService.rimuovi(id);
    }


    @GetMapping("/{id}")
    public ContribuenteDTO findById(@PathVariable(value = "id", required = true) long id) {
        Contribuente contribuente = contribuenteService.caricaSingoloElementoEager(id);

        if (contribuente == null)
            throw new ContribuenteNotFoundException("Contribuente not found con id: " + id);

        return ContribuenteDTO.buildDTOFromModel(contribuente, true);
    }


    @GetMapping("/verificaContenziosi")
    public List<ContribuenteDTO> trovaContenziosi(){
        List<ContribuenteDTO> result = contribuenteService.verificaContenziosi();
        return result;
//        return ResponseEntity.ok(result);
    }





}
