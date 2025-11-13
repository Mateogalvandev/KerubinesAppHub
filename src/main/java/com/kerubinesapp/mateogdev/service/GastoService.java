package com.kerubinesapp.mateogdev.service;

import com.kerubinesapp.mateogdev.dto.GastoDto;
import com.kerubinesapp.mateogdev.model.Gasto;
import com.kerubinesapp.mateogdev.repository.GastoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GastoService implements iGastoService{

    @Autowired
    private GastoRepository gastoRepository;

    @Override
    public Gasto guardarGasto(GastoDto gastoDto) {
        Gasto gasto = new Gasto(
                gastoDto.getCategoria(),
                gastoDto.getDescripcion(),
                gastoDto.getCantidad(),
                gastoDto.getNombreGasto(),
                gastoDto.getFechaGasto(),
                gastoDto.getCosto());

        return gastoRepository.save(gasto);
    }

    @Override
    public List<Gasto> listaGasto() {
        return gastoRepository.findAll();
    }

    @Override
    public Gasto obtenerGastoId(Long id) {
        Gasto gasto = gastoRepository.findById(id).get();
        return gasto;
    }

    @Override
    public Gasto actualizarGasto(Gasto gasto) {
        return gastoRepository.save(gasto);
    }

    @Override
    public void eliminarGato(Long id) {
        gastoRepository.deleteById(id);
    }
}
