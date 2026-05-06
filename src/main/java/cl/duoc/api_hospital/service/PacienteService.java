package cl.duoc.api_hospital.service;

import cl.duoc.api_hospital.model.Paciente;
import cl.duoc.api_hospital.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    @Autowired
    PacienteRepository repository;

    public List<Paciente> listarPacientes(){
        return repository.findAll();
    }

    public List<Paciente> listarPacientesCriticos(){
        return repository.findPacientesByGravedadBetween(1,2);
    }

    public Paciente crearPaciente(Paciente paciente){
        return repository.save(paciente);
    }

    public void actualizarGravedad (long id, int gravedad){
        repository.findById(id).ifPresent(paciente -> {
            paciente.setGravedad(gravedad);
            repository.save(paciente);
        });

    }

    public boolean altaPaciente(long id){
        Paciente paciente = repository.findPacienteById(id);
        if(paciente.getGravedad()>2){
            repository.deleteById(paciente.getId());
            return true;
        }else{
            return false;
        }
    }

}
