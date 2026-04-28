package sn.esmt.gestionalumnis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sn.esmt.gestionalumnis.model.Alumni;

import java.util.List;
import java.util.Optional;

@Repository
public interface AlumniRepository extends JpaRepository<Alumni, Integer> {

    Optional<Alumni> findByMatricule(String matricule);

    @Query("SELECT a.promotion, COUNT(a) FROM Alumni a GROUP BY a.promotion")
    List<Object[]> countAlumniByPromotion();
}
