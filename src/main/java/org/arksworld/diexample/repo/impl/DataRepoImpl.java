package org.arksworld.diexample.repo.impl;

import org.arksworld.diexample.repo.DataRepository;
import org.springframework.stereotype.Component;

@Component
public class DataRepoImpl implements DataRepository {
    @Override
    public String queryDatabase() {
        return "Hello World!";
    }
}
