package com.prova.cartellaesattoriale.repository.cartellaEsattoriale;

import com.prova.cartellaesattoriale.model.CartellaEsattoriale;
import io.micrometer.common.util.StringUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CostumCartellaEsattorialeRepositoryImpl implements CostumCartellaEsattorialeRepository{


    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<CartellaEsattoriale> findByExample(CartellaEsattoriale example) {
        Map<String, Object> paramaterMap = new HashMap<String, Object>();
        List<String> whereClauses = new ArrayList<String>();

        StringBuilder queryBuilder = new StringBuilder("select ce from CartellaEsattoriale ce left join ce.contribuente c where 1=1");

        if (StringUtils.isNotEmpty(example.getDescrizione())) {
            whereClauses.add(" ce.descrizione  like :descrizione ");
            paramaterMap.put("descrizione", "%" + example.getDescrizione() + "%");
        }
        if (example.getDataCreazione() !=null) {
            whereClauses.add(" ce.dataCreazione =: dataCreazione ");
            paramaterMap.put("dataCreazione",   example.getDataCreazione());
        }
        if (example.getImporto() != null) {
            whereClauses.add(" ce.importo =:importo ");
            paramaterMap.put("importo", example.getImporto() );
        }
        if (example.getContribuente() != null) {
            whereClauses.add(" c =: contribuente ");
            paramaterMap.put("contribuente", example.getContribuente());
        }



        queryBuilder.append(!whereClauses.isEmpty()?" and ":"");
        queryBuilder.append(org.apache.commons.lang3.StringUtils.join(whereClauses, " and "));
        TypedQuery<CartellaEsattoriale> typedQuery = entityManager.createQuery(queryBuilder.toString(), CartellaEsattoriale.class);

        for (String key : paramaterMap.keySet()) {
            typedQuery.setParameter(key, paramaterMap.get(key));
        }

        return typedQuery.getResultList();
    }
}
