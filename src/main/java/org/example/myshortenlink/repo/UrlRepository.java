package org.example.myshortenlink.repo;

import org.example.myshortenlink.entity.UrlRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<UrlRecord,Long> {
Optional<UrlRecord> findByUrl(String url);

}


