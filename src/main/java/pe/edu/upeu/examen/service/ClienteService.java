package pe.edu.upeu.examen.service;

import java.util.List;
import java.util.Optional;

import pe.edu.upeu.examen.entity.Cliente;

public interface ClienteService {
  Cliente create(Cliente c);
  Cliente update(Cliente c);
  void delete(Long id);
  Optional<Cliente> read(Long id);
  List<Cliente> readAll();
}