package ni.edu.uam.pateleria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import ni.edu.uam.pateleria.model.EstadoPedido;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class PedidoRequest {

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @NotNull(message = "La fecha del pedido es obligatoria")
    private LocalDate fechaPedido;

    @NotNull(message = "El total es obligatorio")
    private BigDecimal total;

    @NotNull(message = "El estado es obligatorio")
    private EstadoPedido estado;

    @NotNull(message = "El ID del cliente es obligatorio")
    private Long clienteId;
}