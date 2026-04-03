package dev.madiyar.paymenttestproject.repository;


import dev.madiyar.paymenttestproject.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}
