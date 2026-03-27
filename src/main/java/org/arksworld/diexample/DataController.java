package org.arksworld.diexample;

import org.arksworld.diexample.service.DataService;
import org.springframework.stereotype.Component;

@Component
public class DataController {


    private final DataService dataService;
    public DataController(DataService dataService) {
        this.dataService = dataService;
    }

    public String query() {
        return dataService.queryDatabase();
    }
}
