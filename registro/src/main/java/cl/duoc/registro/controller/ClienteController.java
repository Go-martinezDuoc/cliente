package cl.duoc.registro.controller;

import cl.duoc.registro.model.Cliente;
import cl.duoc.registro.service.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/cliente")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> listarCliente() {
        try {
            List<Cliente> lista = clienteService.obtenerTodos();
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<String> agregarCliente(@Valid @RequestBody Cliente cliente) {
       // try {
            clienteService.agregar(cliente);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("cliente agregado correctamente");}

       // }catch (Exception e) {
         //   return ResponseEntity.status(HttpStatus.BAD_REQUEST)
          //          .body("error al agregar al cliente");
 //       }
  //  }

    @DeleteMapping("/{correo}")
    public ResponseEntity<String> eliminarCliente(@PathVariable String correo) {
        try {

            boolean eliminado = clienteService.eliminar(correo);

            if (eliminado) {
                return ResponseEntity.ok("cliente eliminado correctamente");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("cliente no encontrado");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error al eliminar");
        }
    }
}