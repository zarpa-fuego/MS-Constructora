package pe.edu.upeu.ms_ubigeo.service;

import pe.edu.upeu.ms_ubigeo.dto.DepartamentoRequestDTO;
import pe.edu.upeu.ms_ubigeo.dto.DepartamentoResponseDTO;

import java.util.List;

public interface DepartamentoService {
    List<DepartamentoResponseDTO> listar();

    DepartamentoResponseDTO buscarPorId(Integer id);

    DepartamentoResponseDTO guardar(DepartamentoRequestDTO dto);

    DepartamentoResponseDTO actualizar(Integer id, DepartamentoRequestDTO dto);

    void eliminar(Integer id);
}
