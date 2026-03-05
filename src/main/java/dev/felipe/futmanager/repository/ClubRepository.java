package dev.felipe.futmanager.repository;

import dev.felipe.futmanager.entity.Club;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClubRepository extends JpaRepository<Club, Long> {
}
