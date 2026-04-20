package pe.edu.upeu.ms_ubigeo.service;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.upeu.ms_ubigeo.dto.DepartamentoRequestDTO;
import pe.edu.upeu.ms_ubigeo.dto.DepartamentoResponseDTO;
import pe.edu.upeu.ms_ubigeo.entity.Departamento;
import pe.edu.upeu.ms_ubigeo.mapper.DepartamentoMapper;
import pe.edu.upeu.ms_ubigeo.repository.DepartamentoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartamentoServiceImpl implements DepartamentoService {
    private final DepartamentoRepository departamentoRepository;
    private final DepartamentoMapper departamentoMapper;

    @Override
    public List<DepartamentoResponseDTO> listar() {
        return departamentoMapper.toDtoList(departamentoRepository.findAll());
    }

    @Override
    public DepartamentoResponseDTO buscarPorId(Integer id) {
        Departamento departamento = departamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departamento no encontrado"));
        return departamentoMapper.toDto(departamento);
    }

    @Override
    public DepartamentoResponseDTO guardar(DepartamentoRequestDTO dto) {
        Departamento departamento = departamentoMapper.toEntity(dto);
        return departamentoMapper.toDto(departamentoRepository.save(departamento));
    }

    @Override
    public DepartamentoResponseDTO actualizar(Integer id, DepartamentoRequestDTO dto) {
        Departamento departamento = departamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departamento no encontrado"));
        departamento.setNombre(dto.getNombre());
        departamento.setCodigo(dto.getCodigo());
        return departamentoMapper.toDto(departamentoRepository.save(departamento));
    }

    @Override
    public void eliminar(Integer id) {
        departamentoRepository.deleteById(id);
    }


}
