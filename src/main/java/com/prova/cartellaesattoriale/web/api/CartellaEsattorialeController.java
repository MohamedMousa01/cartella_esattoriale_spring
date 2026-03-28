package com.prova.cartellaesattoriale.web.api;

import com.prova.cartellaesattoriale.dto.CartellaEsattorialeDTO;
import com.prova.cartellaesattoriale.dto.ReportDTO;
import com.prova.cartellaesattoriale.model.CartellaEsattoriale;
import com.prova.cartellaesattoriale.service.cartellaEsattoriale.CartellaEsattorialeService;
import com.prova.cartellaesattoriale.web.api.exception.CartellaNotFoundException;
import com.prova.cartellaesattoriale.web.api.exception.IdNotNullForInsertException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/cartellaElettoriale")
public class CartellaEsattorialeController {

    @Autowired
    private CartellaEsattorialeService cartellaService;

    @GetMapping
    public List<CartellaEsattorialeDTO> getAll(){
        return CartellaEsattorialeDTO.createCartellaDTOListFromModelList(cartellaService.listAllElements(true), true);
    }

    @PostMapping
    public CartellaEsattorialeDTO createNew(@Valid @RequestBody CartellaEsattorialeDTO cartellaInput) {
        // se mi viene inviato un id jpa lo interpreta come update ed a me (producer)
        // non sta bene
        if (cartellaInput.getId() != null)
            throw new IdNotNullForInsertException("Non è ammesso fornire un id per la creazione");

        CartellaEsattoriale cartellaInserita = cartellaService.inserisciNuovo(cartellaInput.buildModel());
        return CartellaEsattorialeDTO.buildDTOFromModel(cartellaInserita, false);
    }


    @PutMapping("/{id}")
    public CartellaEsattorialeDTO update(@Valid @RequestBody CartellaEsattorialeDTO cartellaInput, @PathVariable(required = true) Long id) {

        CartellaEsattoriale cartella = cartellaService.caricaSingoloElemento(id);
        if(cartella == null)
            throw new CartellaNotFoundException("Film not found con id: " + id);

        cartellaInput.setId(id);
        CartellaEsattoriale cartellaAggiornato = cartellaService.aggiorna(cartellaInput.buildModel());
        return CartellaEsattorialeDTO.buildCartellaEsattorialeDTOFromModel(cartellaAggiornato,false);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable(required = true) Long id) {
        cartellaService.rimuovi(id);
    }


    @GetMapping("/{id}")
    public CartellaEsattorialeDTO findById(@PathVariable(value = "id", required = true) long id) {
        CartellaEsattoriale cartella = cartellaService.caricaSingoloElementoEager(id);

        if (cartella == null)
            throw new CartellaNotFoundException("Film not found con id: " + id);

        return CartellaEsattorialeDTO.buildDTOFromModel(cartella, true);
    }


    @PostMapping("/search")
    public List<CartellaEsattorialeDTO> search(@RequestBody CartellaEsattorialeDTO example) {
        return CartellaEsattorialeDTO.createCartellaDTOListFromModelList(cartellaService.findByExample(example.buildModel()),
                false);
    }


    @GetMapping("/reportContribuenti")
    public ResponseEntity<ReportDTO> getReport() {
        return ResponseEntity.ok(cartellaService.getReportTotali());
    }


}
