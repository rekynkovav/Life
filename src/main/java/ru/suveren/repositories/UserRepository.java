package ru.suveren.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.suveren.entity.User;

public interface UserRepository extends CrudRepository<User,Long> {

}
