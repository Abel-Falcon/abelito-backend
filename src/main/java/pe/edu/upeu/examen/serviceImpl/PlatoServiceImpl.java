package pe.edu.upeu.examen.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.edu.upeu.examen.dao.PlatoDao;
import pe.edu.upeu.examen.entity.Plato;
import pe.edu.upeu.examen.service.PlatoService;

@Service
public class PlatoServiceImpl implements PlatoService {

  @Autowired
	private PlatoDao platoDao;

  @Override
  public Plato create(Plato p) {
    // TODO Auto-generated method stub
    return platoDao.create(p);
  }

  @Override
  public Plato update(Plato p) {
    // TODO Auto-generated method stub
    return platoDao.update(p);
  }

  @Override
  public void delete(Long id) {
    // TODO Auto-generated method stub
    platoDao.delete(id);
  }

  @Override
  public Optional<Plato> read(Long id) {
    // TODO Auto-generated method stub
    return platoDao.read(id);
  }

  @Override
  public List<Plato> readAll() {
    // TODO Auto-generated method stub
    return platoDao.readAll();
  }
  
}
