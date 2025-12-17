package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class DemoEntityRepositoryTest {

    @Autowired
    private DemoEntityRepository demoEntityRepository;

    @Test
    void getDemoFields() {
        DemoField demoField = new DemoField("Field One");
        DemoEntity entity1 = new DemoEntity(demoField);
        DemoEntity saved1 = demoEntityRepository.save(entity1);
        Set<DemoField> demoFields = demoEntityRepository.getDemoFields(saved1.id);
        assertEquals(1, demoFields.size());
        assertTrue(demoFields.contains(demoField));
    }
}