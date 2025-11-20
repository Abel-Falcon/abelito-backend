package pe.edu.upeu.examen.daoImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import pe.edu.upeu.examen.dao.PlatoDao;
import pe.edu.upeu.examen.entity.Plato;
import pe.edu.upeu.examen.repository.PlatoRepository;

@Component
public class PlatoDaoImpl implements PlatoDao {

  @Autowired
	private PlatoRepository platoRepository;
  @Override
  public Plato create(Plato p) {
    // TODO Auto-generated method stub
    return platoRepository.save(p);
  }

  @Override
  public Plato update(Plato p) {
    // TODO Auto-generated method stub
    return platoRepository.save(p);
  }

  @Override
  public void delete(Long id) {
    // TODO Auto-generated method stub
    platoRepository.deleteById(id);
  }

  @Override
  public Optional<Plato> read(Long id) {
    // TODO Auto-generated method stub
    return platoRepository.findById(id);
  }

  @Override
  public List<Plato> readAll() {
    // TODO Auto-generated method stub
    return platoRepository.findAll();
  }
  
}
