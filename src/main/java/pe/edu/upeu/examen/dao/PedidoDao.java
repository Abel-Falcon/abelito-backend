package pe.edu.upeu.examen.dao;

import java.util.List;
import java.util.Optional;

import pe.edu.upeu.examen.entity.Pedido;

public interface PedidoDao {
  Pedido create(Pedido c);
	Pedido update(Pedido c);
	void delete(Long id);
	Optional<Pedido> read(Long id);
	List<Pedido> readAll();
}
