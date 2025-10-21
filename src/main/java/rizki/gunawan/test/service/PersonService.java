package rizki.gunawan.test.service;

import java.util.UUID;

import rizki.gunawan.test.data.Person;
import rizki.gunawan.test.repository.PersonRepository;

public class PersonService {
    private PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public Person getPerson(String id) {
        return personRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Person not found"));
    }

    public Person register(String name) {
        Person person = new Person(UUID.randomUUID().toString(), name);

        // ini akan gagal jika dipanggil dua kali, karena di unit test hanya boleh
        // dipanggil sekali.
        // personRepository.save(person);

        personRepository.save(person);
        return person;
    }
}