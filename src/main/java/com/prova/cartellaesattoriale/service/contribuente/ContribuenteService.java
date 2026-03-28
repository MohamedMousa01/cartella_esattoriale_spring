package com.prova.cartellaesattoriale.service.contribuente;

import com.prova.cartellaesattoriale.dto.ContribuenteDTO;
import com.prova.cartellaesattoriale.model.Contribuente;
import java.util.List;

public interface ContribuenteService {

    List<Contribuente> listAllElements(boolean eager);

    Contribuente caricaSingoloElemento(Long id);

    Contribuente caricaSingoloElementoEager(Long id);

    Contribuente aggiorna(Contribuente contribuenteInstance);

    Contribuente inserisciNuovo(Contribuente contribuenteInstance);

    void rimuovi(Long idToRemove);

    List<ContribuenteDTO> verificaContenziosi();
}
