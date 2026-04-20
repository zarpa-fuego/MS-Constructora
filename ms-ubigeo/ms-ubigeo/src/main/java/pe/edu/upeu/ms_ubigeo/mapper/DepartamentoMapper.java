package pe.edu.upeu.ms_ubigeo.mapper;

import org.mapstruct.Mapper;
import pe.edu.upeu.ms_ubigeo.dto.DepartamentoRequestDTO;
import pe.edu.upeu.ms_ubigeo.dto.DepartamentoResponseDTO;
import pe.edu.upeu.ms_ubigeo.entity.Departamento;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DepartamentoMapper {
    Departamento toEntity(DepartamentoRequestDTO dto);
    DepartamentoResponseDTO toDto(Departamento entity);
    List<DepartamentoResponseDTO> toDtoList(List<Departamento> entities);
}
