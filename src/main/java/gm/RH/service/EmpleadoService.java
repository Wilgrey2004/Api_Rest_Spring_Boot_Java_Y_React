package gm.RH.service;

import gm.RH.entity.Empleado;

import java.util.List;
import java.util.Optional;


public interface EmpleadoService {

    List<Empleado> listarEmpleados();

    Optional<Empleado> obtenerEmpleadoPorId(Long id);

    Empleado guardarEmpleado(Empleado empleado);

    Empleado actualizarEmpleado(Long id, Empleado empleado);

    void eliminarEmpleado(Long id);
}
