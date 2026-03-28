package com.prova.cartellaesattoriale.repository.cartellaEsattoriale;

import com.prova.cartellaesattoriale.model.CartellaEsattoriale;

import java.util.List;

public interface CostumCartellaEsattorialeRepository {

    List<CartellaEsattoriale> findByExample(CartellaEsattoriale example);
}
