package cl.duoc.registro.service;
import cl.duoc.registro.model.Cliente;
import cl.duoc.registro.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class ClienteService {
    private ClienteRepository clienteRepository;
    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> obtenerTodos(){
        return clienteRepository.findAll();
    }

    public void agregar(Cliente cliente){
        clienteRepository.save(cliente);
    }

    public boolean eliminar(String correo){
        return clienteRepository.deletebycorreo(correo);

    }
}
