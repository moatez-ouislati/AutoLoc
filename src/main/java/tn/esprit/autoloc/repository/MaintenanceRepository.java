package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Maintenance;

import java.util.List;

public interface MaintenanceRepository extends JpaRepository<Maintenance,Long> {

    @Query("select m from Maintenance m where m.vehicule.idVehicule = :id")
    List<Maintenance> findByVehiculeIdJpql(@Param("id") Long id);


}