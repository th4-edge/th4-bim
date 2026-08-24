package com.th4.edge.bim.material.repository;

import com.th4.edge.bim.material.model.Brand;
import com.th4.edge.bim.material.model.Series;
import com.th4.edge.framework.data.jpa.repository.JpaRepository;

public interface SeriesRepository extends JpaRepository<Series, Long> {

    boolean existsByBrand(Brand brand);

    int countByBrand(Brand brand);
}
