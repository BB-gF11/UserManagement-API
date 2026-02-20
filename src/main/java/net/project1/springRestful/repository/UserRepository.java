package net.project1.springRestful.repository;

import net.project1.springRestful.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
