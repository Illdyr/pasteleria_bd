package ni.edu.uam.pateleria.service;

import ni.edu.uam.pateleria.dto.ClienteRequest;
import ni.edu.uam.pateleria.exception.ResourceNotFoundException;
import ni.edu.uam.pateleria.model.Cliente;
import ni.edu.uam.pateleria.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    public Cliente buscarClientePorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));
    }

    public Cliente crearCliente(ClienteRequest request) {
        Cliente cliente = new Cliente();

        cliente.setNombre(request.getNombre());
        cliente.setTelefono(request.getTelefono());
        cliente.setCorreo(request.getCorreo());
        cliente.setDireccion(request.getDireccion());

        return clienteRepository.save(cliente);
    }

    public Cliente actualizarCliente(Long id, ClienteRequest request) {
        Cliente cliente = buscarClientePorId(id);

        cliente.setNombre(request.getNombre());
        cliente.setTelefono(request.getTelefono());
        cliente.setCorreo(request.getCorreo());
        cliente.setDireccion(request.getDireccion());

        return clienteRepository.save(cliente);
    }

    public void eliminarCliente(Long id) {
        Cliente cliente = buscarClientePorId(id);
        clienteRepository.delete(cliente);
    }
}