package pe.edu.upeu.examen.dao;

import java.util.List;
import java.util.Optional;

import pe.edu.upeu.examen.entity.Plato;

public interface PlatoDao {

  Plato create(Plato p);
	Plato update(Plato p);
	void delete(Long id);
	Optional<Plato> read(Long id);
	List<Plato> readAll();
  
}
