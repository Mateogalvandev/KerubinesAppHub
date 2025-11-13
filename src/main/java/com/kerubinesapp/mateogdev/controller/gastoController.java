package com.kerubinesapp.mateogdev.controller;

import com.kerubinesapp.mateogdev.dto.GastoDto;
import com.kerubinesapp.mateogdev.model.Gasto;
import com.kerubinesapp.mateogdev.service.GastoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/gastos")
public class gastoController {

    @Autowired
    private GastoService gastoService;

    @ModelAttribute("gasto")
    public GastoDto gastoDto() {
        return new GastoDto();
    }

    @GetMapping("/crear")
    public String crearGasto(Model model){
        return "gastoCrear";
    }

    @PostMapping("/crear/post")
    public String crearGastoPost(@ModelAttribute("gasto") GastoDto gastoDto){
        gastoService.guardarGasto(gastoDto);

        return "redirect:/gastos/administrar";
    }

        @GetMapping("/administrar")
        public String administrarGasto(Model model){
            model.addAttribute("gastoTabla", gastoService.listaGasto());
            return "gastoTabla";
        }

    @GetMapping("/editar/{id}")
    public String editarProducto(@PathVariable Long id, Model model){
        model.addAttribute("gastoEditar", gastoService.obtenerGastoId(id));
        return "gastoEditar";
    }

    @PostMapping("/editar/post/{id}")
    public String gastoEditarPost(@PathVariable Long id,
                                    @ModelAttribute("gastoEditar") GastoDto gastoDto,
                                    Model model) {
        Gasto gastoExistente = gastoService.obtenerGastoId(id);
        gastoExistente.setCategoria(gastoDto.getCategoria());
        gastoExistente.setDescripcion(gastoDto.getDescripcion());
        gastoExistente.setCantidad(gastoDto.getCantidad());
        gastoExistente.setNombreGasto(gastoDto.getNombreGasto());
        gastoExistente.setFechaGasto(gastoDto.getFechaGasto());
        gastoService.actualizarGasto(gastoExistente);
        return "redirect:/gastos/administrar";
    }

    @GetMapping("/eliminar/{id}")
    public String gastoEliminar(@PathVariable Long id) {
        gastoService.eliminarGato(id);
        return "redirect:/gastos/administrar";
    }

}
