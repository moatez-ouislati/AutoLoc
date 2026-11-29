package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Vehicule;
import org.springframework.data.jpa.repository.Query;


import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {

    List<Vehicule> findDistinctByReservationsContratIdContrat(Long idContrat);


    @Query("select v from Vehicule v, Maintenance m where m.vehicule = v and m.idMaintenance = :id")
    List<Vehicule> findByMaintenanceIdJpql(@Param("id") Long id);

    @Query(value = "select v.* from vehicule v join maintenance m on m.vehicule_id_vehicule = v.id_vehicule where m.id_maintenance = :id",
            nativeQuery = true)
    List<Vehicule> findByMaintenanceIdSql(@Param("id") Long id);

}
