package org.arksworld.diexample.service.impl;

import org.arksworld.diexample.repo.DataRepository;
import org.arksworld.diexample.service.DataService;
import org.springframework.stereotype.Component;

@Component
public class DataServiceImpl implements DataService {

    private final DataRepository dataRepository;

    public DataServiceImpl(DataRepository dataRepository) {
        this.dataRepository = dataRepository;
    }

    @Override
    public String queryDatabase() {
        return dataRepository.queryDatabase();
    }
}
