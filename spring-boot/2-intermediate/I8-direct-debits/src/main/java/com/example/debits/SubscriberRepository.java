package com.example.debits;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriberRepository extends JpaRepository<Subscriber, Long> {

    List<Subscriber> findByActiveTrue();
}
