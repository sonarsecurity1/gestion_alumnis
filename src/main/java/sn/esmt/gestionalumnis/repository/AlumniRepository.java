package sn.esmt.gestionalumnis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.esmt.gestionalumnis.model.Alumni;

import java.util.Optional;

@Repository
public interface AlumniRepository extends JpaRepository<Alumni, Integer> {

    Optional<Alumni> findByMatricule(String matricule);

    @org.springframework.data.jpa.repository.Query("SELECT a.promotion, COUNT(a) FROM Alumni a GROUP BY a.promotion")
    java.util.List<Object[]> countAlumniByPromotion();
}
