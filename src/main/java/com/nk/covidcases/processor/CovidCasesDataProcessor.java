package com.nk.covidcases.processor;

import com.nk.covidcases.beans.CovidCases;
import org.springframework.batch.item.ItemProcessor;

public class CovidCasesDataProcessor implements ItemProcessor<CovidCases, CovidCases> {
    @Override
    public CovidCases process(CovidCases covidCases) throws Exception {
        covidCases.setCountry(covidCases.getCountry().toUpperCase());
        return covidCases;
    }
}
