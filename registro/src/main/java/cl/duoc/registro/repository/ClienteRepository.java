package cl.duoc.registro.repository;

import cl.duoc.registro.model.Cliente;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.ArrayList;

@Repository
public class ClienteRepository {
    private List<Cliente> clientes = new ArrayList<>();

   //retornar todos los clientes
    public List <Cliente> findAll( ){
        return clientes;
    }

    //agrega producto
    public void save (Cliente cliente){
        clientes.add(cliente);
    }

    //borrar si se encuentra
    public boolean deletebycorreo (String correo) {
        return clientes.removeIf(cliente -> cliente.getCorreo().equals(correo));
    }
}

