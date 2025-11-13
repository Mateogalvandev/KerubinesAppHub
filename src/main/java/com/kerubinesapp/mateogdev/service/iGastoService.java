package com.kerubinesapp.mateogdev.service;

import com.kerubinesapp.mateogdev.dto.GastoDto;
import com.kerubinesapp.mateogdev.model.Gasto;
import com.kerubinesapp.mateogdev.model.Producto;

import java.util.List;

public interface iGastoService {

    public Gasto guardarGasto(GastoDto gastoDto);
    public List<Gasto> listaGasto();

    public Gasto obtenerGastoId(Long id);

    public Gasto actualizarGasto(Gasto gasto);

    public void eliminarGato(Long id);
}
