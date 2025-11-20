package pe.edu.upeu.examen.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import pe.edu.upeu.examen.entity.Pedido;
import pe.edu.upeu.examen.service.PedidoService;

@RestController
@RequestMapping("/api/pedido")
public class PedidoController {

  @Autowired
  private PedidoService pedidoService;

  @GetMapping
  public ResponseEntity<List<Pedido>> readAll() {
    try {
      List<Pedido> pedidos = pedidoService.readAll();
      if (pedidos.isEmpty()) {
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
      }
      return new ResponseEntity<>(pedidos, HttpStatus.OK);
    } catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  @PostMapping
  public ResponseEntity<Pedido> createPedido(@Valid @RequestBody Pedido pedido) {
    try {
      Pedido p = pedidoService.create(pedido);
      return new ResponseEntity<>(p, HttpStatus.CREATED);
    } catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  @GetMapping("/{id}")
  public ResponseEntity<Pedido> read(@PathVariable("id") Long id) {
    try {
      Optional<Pedido> p = pedidoService.read(id);
      return p.map(pedido -> new ResponseEntity<>(pedido, HttpStatus.OK))
              .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    } catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<HttpStatus> delete(@PathVariable("id") Long id) {
    try {
      pedidoService.delete(id);
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    } catch (Exception e) {
      return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  @PutMapping("/{id}")
  public ResponseEntity<Pedido> update(@PathVariable("id") Long id, @Valid @RequestBody Pedido pedido) {
    Optional<Pedido> existingPedido = pedidoService.read(id);
    if (existingPedido.isEmpty()) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    try {
      pedido.setId(id);
      return new ResponseEntity<>(pedidoService.update(pedido), HttpStatus.OK);
    } catch (Exception e) {
      return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }
}