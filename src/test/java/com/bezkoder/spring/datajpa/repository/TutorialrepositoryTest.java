package com.bezkoder.spring.datajpa.repository;

import com.bezkoder.spring.datajpa.model.Tutorial;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)

class TutorialRepositoryTest {

    @Autowired
    private TutorialRepository tutorialrepository;
@Test
void shouldSaveTutorial() {

    Tutorial tutorial = new Tutorial(
            "Spring Boot",
            "Spring Boot Basics",
            true
    );

    Tutorial savedTutorial = tutorialrepository.save(tutorial);

    assertNotNull(savedTutorial);
    assertNotNull(savedTutorial.getId());
    assertEquals("Spring Boot", savedTutorial.getTitle());
}
@Test
void shouldFindTutorialById() {

    Tutorial tutorial = tutorialrepository.save(
            new Tutorial(
                    "Java",
                    "Core Java",
                    false
            )
    );

    Tutorial foundTutorial = tutorialrepository
            .findById(tutorial.getId())
            .orElse(null);

    assertNotNull(foundTutorial);
    assertEquals("Java", foundTutorial.getTitle());
}
}
