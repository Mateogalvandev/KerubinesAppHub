package com.kerubinesapp.mateogdev.service;

import com.kerubinesapp.mateogdev.dto.ItemVentaDto;
import com.kerubinesapp.mateogdev.dto.VentaDto;
import com.kerubinesapp.mateogdev.model.ItemVenta;
import com.kerubinesapp.mateogdev.model.Producto;
import com.kerubinesapp.mateogdev.model.Usuario;
import com.kerubinesapp.mateogdev.model.Venta;
import com.kerubinesapp.mateogdev.repository.ItemVentaRepository;
import com.kerubinesapp.mateogdev.repository.ProductoRepository;
import com.kerubinesapp.mateogdev.repository.UsuarioRepository;
import com.kerubinesapp.mateogdev.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class VentaService implements IVentaService {

    @Autowired
    private ItemVentaRepository itemVentaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public Venta guardarVenta(VentaDto ventaDto) {

        // Crear la venta con los campos comunes
        Venta venta = new Venta(
                ventaDto.getIdVenta(),
                ventaDto.getNombreCliente(),
                ventaDto.getNumeroCliente(),
                ventaDto.getDate(),
                ventaDto.getTotal(),
                ventaDto.getModalidadVenta(),
                ventaDto.getTipoDeVenta(),
                ventaDto.getPorcentaje()
        );

        // ⬇ Campos ESPECÍFICOS de TARJETA
        venta.setTarjetaProcesador(ventaDto.getTarjetaProcesador());
        venta.setTarjetaModo(ventaDto.getTarjetaModo());
        venta.setTarjetaCuotas(ventaDto.getTarjetaCuotas());

        // Validaciones de pago con tarjeta
        if ("TARJETA".equals(ventaDto.getTipoDeVenta())) {

            if (ventaDto.getTarjetaProcesador() == null || ventaDto.getTarjetaProcesador().isEmpty()) {
                throw new RuntimeException("Debe seleccionar el procesador de tarjeta.");
            }

            if (ventaDto.getTarjetaModo() == null || ventaDto.getTarjetaModo().isEmpty()) {
                throw new RuntimeException("Debe seleccionar si es 1 pago o cuotas.");
            }

            if ("CUOTAS".equals(ventaDto.getTarjetaModo())) {
                if (ventaDto.getTarjetaCuotas() == null ||
                        !(ventaDto.getTarjetaCuotas() == 1 ||
                                ventaDto.getTarjetaCuotas() == 3 ||
                                ventaDto.getTarjetaCuotas() == 6 ||
                                ventaDto.getTarjetaCuotas() == 9)) {

                    throw new RuntimeException("Debe seleccionar la cantidad de cuotas: 1, 3, 6 o 9.");
                }
            }
        }

        // Vendedor logueado
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Usuario usuario = usuarioRepository.findByUsername(username);
        venta.setUsuarioVenta(usuario);

        // Guardar la venta para obtener ID
        Venta ventaGuardada = ventaRepository.save(venta);

        // Procesar ítems
        double subtotal = 0;

        for (ItemVentaDto itemDto : ventaDto.getItems()) {

            Producto producto = productoRepository.findById(itemDto.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            if (producto.getStock() < itemDto.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para " + producto.getNombreProducto());
            }

            ItemVenta itemVenta = new ItemVenta();
            itemVenta.setVenta(ventaGuardada);
            itemVenta.setProducto(producto);
            itemVenta.setCantidad(itemDto.getCantidad());
            itemVenta.setPrecioUnitario(producto.getCosto());

            producto.setStock(producto.getStock() - itemDto.getCantidad());
            productoRepository.save(producto);

            itemVentaRepository.save(itemVenta);

            subtotal += itemVenta.calcularSubTotal();
        }

        // Calcular porcentaje
        double porcentaje = ventaDto.getPorcentaje() != null ? ventaDto.getPorcentaje() : 0.0;
        double total = subtotal * (1 + porcentaje / 100);

        // Guardar total
        ventaGuardada.setTotal(total);

        return ventaRepository.save(ventaGuardada);
    }

    @Override
    public List<Venta> listaVenta() {
        return ventaRepository.findAllWithItemsAndProducts();
    }

    @Override
    public Venta obtenerVentaId(Long id) {
        Venta venta = ventaRepository.findById(id).get();
        return venta;
    }

    @Transactional
    public Venta actualizarVenta(Long id, VentaDto ventaDto) {

        // ====== 1. Buscar venta existente ======
        Venta ventaExistente = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada con ID: " + id));

        // ====== 2. VALIDACIONES DE TARJETA ======

        if ("TARJETA".equals(ventaDto.getTipoDeVenta())) {

            // Validar procesador
            if (ventaDto.getTarjetaProcesador() == null || ventaDto.getTarjetaProcesador().isEmpty()) {
                throw new RuntimeException("Debe seleccionar un procesador (Mercado Pago o Getnet)");
            }

            // Validar tipo de pago
            if (ventaDto.getTarjetaModo() == null || ventaDto.getTarjetaModo().isEmpty()) {
                throw new RuntimeException("Debe seleccionar si es 1 pago o cuotas");
            }

            // Validar cuotas solo si CUOTAS
            if ("CUOTAS".equals(ventaDto.getTarjetaModo())) {
                if (ventaDto.getTarjetaCuotas() == null || ventaDto.getTarjetaCuotas() < 1) {
                    throw new RuntimeException("Debe seleccionar cantidad de cuotas");
                }
            }
        }

        // ====== 3. Actualizar campos base ======
        ventaExistente.setNombreCliente(ventaDto.getNombreCliente());
        ventaExistente.setNumeroCliente(ventaDto.getNumeroCliente());
        ventaExistente.setTipoDeVenta(ventaDto.getTipoDeVenta());
        ventaExistente.setModalidadVenta(ventaDto.getModalidadVenta());
        ventaExistente.setPorcentaje(ventaDto.getPorcentaje());

        // ====== 4. Actualizar datos de tarjeta ======
        ventaExistente.setTarjetaProcesador(ventaDto.getTarjetaProcesador());
        ventaExistente.setTarjetaModo(ventaDto.getTarjetaModo());
        ventaExistente.setTarjetaCuotas(ventaDto.getTarjetaCuotas());

        // ====== 5. Sincronizar Items ======

        // Convertimos los items entrantes a un mapa (productoId -> DTO)
        Map<Long, ItemVentaDto> incomingItemsMap = ventaDto.getItems().stream()
                .collect(Collectors.toMap(ItemVentaDto::getProductoId, item -> item));

        // Items que debemos borrar
        Set<ItemVenta> itemsToRemove = ventaExistente.getItems().stream()
                .filter(existingItem -> !incomingItemsMap.containsKey(existingItem.getProducto().getIdProducto()))
                .collect(Collectors.toSet());

        ventaExistente.getItems().removeAll(itemsToRemove);

        // Actualizar o agregar nuevos ítems
        for (ItemVentaDto itemDto : ventaDto.getItems()) {

            Producto producto = productoRepository.findById(itemDto.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + itemDto.getProductoId()));

            // ¿Ya existe el item?
            ItemVenta existingItem = ventaExistente.getItems().stream()
                    .filter(item -> item.getProducto().getIdProducto().equals(itemDto.getProductoId()))
                    .findFirst()
                    .orElse(null);

            if (existingItem != null) {
                existingItem.setCantidad(itemDto.getCantidad());
                existingItem.setPrecioUnitario(itemDto.getPrecioUnitario());
            } else {
                ItemVenta newItem = new ItemVenta(ventaExistente, producto, itemDto.getCantidad());
                newItem.setPrecioUnitario(itemDto.getPrecioUnitario());
                ventaExistente.getItems().add(newItem);
            }
        }

        // ====== 6. Recalcular subtotal ======
        double subtotal = ventaExistente.getItems().stream()
                .mapToDouble(ItemVenta::calcularSubTotal)
                .sum();

        // ====== 7. Aplicar porcentaje ======
        double porcentaje = ventaDto.getPorcentaje() != null ? ventaDto.getPorcentaje() : 0.0;
        double total = subtotal * (1 + porcentaje / 100);

        ventaExistente.setTotal(total);

        // ====== 8. Guardar ======
        return ventaRepository.save(ventaExistente);
    }

    @Override
    public void eliminarVenta(Long id) {
        ventaRepository.deleteById(id);
    }
}
