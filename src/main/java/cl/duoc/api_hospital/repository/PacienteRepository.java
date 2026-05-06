package cl.duoc.api_hospital.repository;

import cl.duoc.api_hospital.model.Paciente;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    @Transactional
    Paciente findPacienteById(long id);

    @Transactional
    List<Paciente> findPacientesByGravedadBetween(int gravedadAfter, int gravedadBefore);
}
