package org.arksworld.diexample;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class DataControllerTest {

    @Autowired
    private DataController dataController;

    @Test
    public void testDataController() {
        System.out.println(dataController.query());
    }
}
