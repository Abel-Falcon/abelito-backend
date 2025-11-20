package pe.edu.upeu.examen.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.edu.upeu.examen.dao.PedidoDao;
import pe.edu.upeu.examen.entity.Pedido;
import pe.edu.upeu.examen.service.PedidoService;

@Service
public class PedidoServiceImpl implements PedidoService {

  @Autowired
  private PedidoDao pedidoDao;

  @Override
  public Pedido create(Pedido p) {
    return pedidoDao.create(p);
  }

  @Override
  public Pedido update(Pedido p) {
    return pedidoDao.update(p);
  }

  @Override
  public void delete(Long id) {
    pedidoDao.delete(id);
  }

  @Override
  public Optional<Pedido> read(Long id) {
    return pedidoDao.read(id);
  }

  @Override
  public List<Pedido> readAll() {
    return pedidoDao.readAll();
  }
}