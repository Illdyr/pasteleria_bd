package ni.edu.uam.pateleria.service;

import ni.edu.uam.pateleria.dto.PedidoRequest;
import ni.edu.uam.pateleria.exception.ResourceNotFoundException;
import ni.edu.uam.pateleria.model.Cliente;
import ni.edu.uam.pateleria.model.Pedido;
import ni.edu.uam.pateleria.repository.ClienteRepository;
import ni.edu.uam.pateleria.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;

    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
    }

    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    public Pedido buscarPedidoPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
    }

    public List<Pedido> listarPedidosPorCliente(Long clienteId) {
        if (!clienteRepository.existsById(clienteId)) {
            throw new ResourceNotFoundException("Cliente no encontrado con ID: " + clienteId);
        }

        return pedidoRepository.findByClienteId(clienteId);
    }

    public Pedido crearPedido(PedidoRequest request) {
        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + request.getClienteId()));

        Pedido pedido = new Pedido();

        pedido.setDescripcion(request.getDescripcion());
        pedido.setFechaPedido(request.getFechaPedido());
        pedido.setTotal(request.getTotal());
        pedido.setEstado(request.getEstado());
        pedido.setCliente(cliente);

        return pedidoRepository.save(pedido);
    }

    public Pedido actualizarPedido(Long id, PedidoRequest request) {
        Pedido pedido = buscarPedidoPorId(id);

        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + request.getClienteId()));

        pedido.setDescripcion(request.getDescripcion());
        pedido.setFechaPedido(request.getFechaPedido());
        pedido.setTotal(request.getTotal());
        pedido.setEstado(request.getEstado());
        pedido.setCliente(cliente);

        return pedidoRepository.save(pedido);
    }

    public void eliminarPedido(Long id) {
        Pedido pedido = buscarPedidoPorId(id);
        pedidoRepository.delete(pedido);
    }
}