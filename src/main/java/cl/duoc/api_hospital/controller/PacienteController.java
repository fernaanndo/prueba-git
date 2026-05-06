package cl.duoc.api_hospital.controller;

import cl.duoc.api_hospital.model.Paciente;
import cl.duoc.api_hospital.service.PacienteService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pacientes")
public class PacienteController {

    @Autowired
    PacienteService service;

    @GetMapping
    public ResponseEntity<List<Paciente>> listarPacientes(){
        return ResponseEntity.ok(service.listarPacientes());
    }


    @GetMapping("/criticos")
    public ResponseEntity<List<Paciente>> listarPacientesCriticos(){
        return ResponseEntity.ok(service.listarPacientesCriticos());
    }

    @PostMapping
    public ResponseEntity<Paciente> crearPaciente(@Valid @RequestBody Paciente paciente){
        try{
            return ResponseEntity.ok(service.crearPaciente(paciente));
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

    }

    // La gravedad se entrega en el body de la request, SIN LLAVES PARA JSON, pasar el numero de la gravedad directamente
    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarGravedad(@PathVariable long id,@Valid @RequestBody int gravedad){
        try{
            service.actualizarGravedad(id, gravedad);
            return ResponseEntity.ok("Paciente actualizado correctamente");
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error al actualizar paciente: "+e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> altaPaciente(@PathVariable long id) {
        try {
            if (service.altaPaciente(id)) {
                return ResponseEntity.ok("Paciente dado de alta corrctamente");
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No se puede dar de alta a un paciente con esa gravedad");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error al dar de alta al paciente: " + e.getMessage());
        }

    }
}
