package rizki.gunawan.test.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.only;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import rizki.gunawan.test.data.Person;
import rizki.gunawan.test.repository.PersonRepository;

// Menggunakan MockitoExtension untuk mengaktifkan fitur Mockito
@ExtendWith(MockitoExtension.class)
public class PersonServiceTest {
    // Mocking object untuk PersonRepository
    @Mock
    private PersonRepository personRepository;

    private PersonService personService;

    @BeforeEach
    public void setUp() {
        personService = new PersonService(personRepository);
    }

    @Test
    public void testGetPersonNotFound() {
        assertThrows(IllegalArgumentException.class, () -> personService.getPerson("invalid id"));
    }

    @Test
    public void testGetPersonSuccess() {
        // Mengatur behavior mock object personRepository.
        // findById dipanggil nantinya di personService.getPerson().
        // Ketika dipanggil dengan "123", maka mengembalikan Optional berisi Person.
        when(personRepository.findById("123")).thenReturn(Optional.of(new Person("123", "Rizki")));

        Person person = personService.getPerson("123");

        assertNotNull(person);
        assertEquals("123", person.getId());
        assertEquals("Rizki", person.getName());
    }

    @Test
    public void testRegisterSuccess() {
        Person person = personService.register("Rizki");
        assertEquals("Rizki", person.getName());
        assertNotNull(person.getId());

        // Memastikan method personRepository.save() dipanggil sekali dengan argumen
        // Person yang sesuai.
        // Ini memastikan bahwa personRepository.save() benar-benar dipanggil di dalam
        // personService.register().
        verify(personRepository, only()).save(new Person(person.getId(), person.getName()));
    }
}