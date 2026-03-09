package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pro.sky.java.course2.examinerservice.domain.Question;

import static org.junit.jupiter.api.Assertions.*;

class JavaQuestionServiceTest {

    private JavaQuestionService service;

    @BeforeEach
    void setUp() {
        service = new JavaQuestionService();
    }

    @Test
    void addQuestionTest() {

        Question question = service.add("Q1", "A1");

        assertTrue(service.getAll().contains(question));
    }

    @Test
    void addQuestionObjectTest() {

        Question q = new Question("Q2", "A2");

        service.add(q);

        assertTrue(service.getAll().contains(q));
    }

    @Test
    void removeQuestionTest() {

        Question q = service.add("Q3", "A3");

        service.remove(q);

        assertFalse(service.getAll().contains(q));
    }

    @Test
    void getAllTest() {

        service.add("Q1", "A1");

        assertEquals(1, service.getAll().size());
    }

    @Test
    void getRandomQuestionTest() {

        service.add("Q1", "A1");

        Question q = service.getRandomQuestion();

        assertNotNull(q);
    }

    @Test
    void duplicateAddTest() {

        service.add("Q1", "A1");
        service.add("Q1", "A1");

        assertEquals(1, service.getAll().size());
    }
}
