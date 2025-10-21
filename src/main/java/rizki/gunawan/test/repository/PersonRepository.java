package rizki.gunawan.test.repository;

import java.util.Optional;

import rizki.gunawan.test.data.Person;

public interface PersonRepository {
    Optional<Person> findById(String id);

    void save(Person person);
}