package pe.edu.upeu.examen.daoImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import pe.edu.upeu.examen.dao.PedidoDao;
import pe.edu.upeu.examen.entity.Pedido;
import pe.edu.upeu.examen.repository.PedidoRepository;

@Component
public class PedidoDaoImpl implements PedidoDao {

  @Autowired
  private PedidoRepository pedidoRepository;

  @Override
  public Pedido create(Pedido p) {
    return pedidoRepository.save(p);
  }

  @Override
  public Pedido update(Pedido p) {
    return pedidoRepository.save(p);
  }

  @Override
  public void delete(Long id) {
    pedidoRepository.deleteById(id);
  }

  @Override
  public Optional<Pedido> read(Long id) {
    return pedidoRepository.findById(id);
  }

  @Override
  public List<Pedido> readAll() {
    return pedidoRepository.findAll();
  }
}