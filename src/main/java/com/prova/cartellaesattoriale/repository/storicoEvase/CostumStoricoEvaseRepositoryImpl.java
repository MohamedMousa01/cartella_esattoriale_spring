package com.prova.cartellaesattoriale.repository.storicoEvase;

import com.prova.cartellaesattoriale.model.CartellaEsattoriale;
import com.prova.cartellaesattoriale.model.StoricoEvase;
import io.micrometer.common.util.StringUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CostumStoricoEvaseRepositoryImpl implements CostumStoricoEvaseRepository{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<StoricoEvase> findByExample(StoricoEvase example) {
        Map<String, Object> parameterMap = new HashMap<>();
        List<String> whereClauses = new ArrayList<>();

        // La query punta all'entità StoricoEvase e non ha join
        StringBuilder queryBuilder = new StringBuilder("select s from StoricoEvase s where 1=1 ");

        if (org.apache.commons.lang3.StringUtils.isNotEmpty(example.getIdCartellaOld())) {
            whereClauses.add(" s.idCartellaOld = :idCartellaOld ");
            parameterMap.put("idCartellaOld", example.getIdCartellaOld());
        }

        if (org.apache.commons.lang3.StringUtils.isNotEmpty(example.getDescrizioneOld())) {
            whereClauses.add(" s.descrizioneOld like :descrizioneOld ");
            parameterMap.put("descrizioneOld", "%" + example.getDescrizioneOld() + "%");
        }

        if (example.getImportoOld() != null) {
            whereClauses.add(" s.importoOld = :importoOld ");
            parameterMap.put("importoOld", example.getImportoOld());
        }

        if (example.getDataCreazioneOld() != null) {
            whereClauses.add(" s.dataCreazioneOld = :dataCreazioneOld ");
            parameterMap.put("dataCreazioneOld", example.getDataCreazioneOld());
        }

        if (org.apache.commons.lang3.StringUtils.isNotEmpty(example.getCodiceFiscaleOld())) {
            whereClauses.add(" s.codiceFiscaleOld like :codiceFiscaleOld ");
            parameterMap.put("codiceFiscaleOld", "%" + example.getCodiceFiscaleOld() + "%");
        }

        if (org.apache.commons.lang3.StringUtils.isNotEmpty(example.getCognomeContribuenteOld())) {
            whereClauses.add(" s.cognomeContribuenteOld like :cognomeOld ");
            parameterMap.put("cognomeOld", "%" + example.getCognomeContribuenteOld() + "%");
        }

        // Costruzione dinamica della query
        if (!whereClauses.isEmpty()) {
            queryBuilder.append(" and ").append(org.apache.commons.lang3.StringUtils.join(whereClauses, " and "));
        }

        TypedQuery<StoricoEvase> typedQuery = entityManager.createQuery(queryBuilder.toString(), StoricoEvase.class);

        // Settaggio parametri
        for (String key : parameterMap.keySet()) {
            typedQuery.setParameter(key, parameterMap.get(key));
        }

        return typedQuery.getResultList();
    }
}
