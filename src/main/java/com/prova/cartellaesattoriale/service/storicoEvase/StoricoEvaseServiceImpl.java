package com.prova.cartellaesattoriale.service.storicoEvase;


import com.prova.cartellaesattoriale.model.StoricoEvase;
import com.prova.cartellaesattoriale.repository.storicoEvase.StoricoEvaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StoricoEvaseServiceImpl implements StoricoEvaseService{

    @Autowired
    StoricoEvaseRepository repository;

    @Transactional
    public StoricoEvase inserisciNuovo(StoricoEvase storicoInstance){
        return repository.save(storicoInstance);
    }

    public List<StoricoEvase> findByExample(StoricoEvase example) {
        return repository.findByExample(example);
    }
}
