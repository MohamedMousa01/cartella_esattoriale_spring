package com.prova.cartellaesattoriale.web.api;

import com.prova.cartellaesattoriale.dto.CartellaEsattorialeDTO;
import com.prova.cartellaesattoriale.dto.StoricoEvaseDTO;
import com.prova.cartellaesattoriale.model.CartellaEsattoriale;
import com.prova.cartellaesattoriale.model.StoricoEvase;
import com.prova.cartellaesattoriale.service.cartellaEsattoriale.CartellaEsattorialeService;
import com.prova.cartellaesattoriale.service.storicoEvase.StoricoEvaseService;
import com.prova.cartellaesattoriale.web.api.exception.IdNotNullForInsertException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/storicoEvase")
public class StoricoEvaseController {

    @Autowired
    private StoricoEvaseService storicoEvaseService;

    @PostMapping
    public StoricoEvaseDTO createNew(@Valid @RequestBody StoricoEvaseDTO cartellaInput) {
        // se mi viene inviato un id jpa lo interpreta come update ed a me (producer)
        // non sta bene
        if (cartellaInput.getId() != null)
            throw new IdNotNullForInsertException("Non è ammesso fornire un id per la creazione");

        StoricoEvase storicoInserito = storicoEvaseService.inserisciNuovo(cartellaInput.buildModel());
        return StoricoEvaseDTO.buildDTOFromModel(storicoInserito);
    }

    @PostMapping("/search")
    public List<StoricoEvaseDTO> search(@RequestBody StoricoEvaseDTO example) {
        return StoricoEvaseDTO.createListFromModelList(storicoEvaseService.findByExample(example.buildModel()));
    }



}
