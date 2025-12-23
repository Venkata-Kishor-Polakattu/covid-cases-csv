package com.nk.covidcases.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.nk.covidcases.beans.CovidCases;

public interface CovidCasesRepository extends JpaRepository<CovidCases, String> {
}
