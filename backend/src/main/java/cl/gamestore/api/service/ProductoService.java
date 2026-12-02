package cl.gamestore.api.service;

import cl.gamestore.api.model.Producto;
import cl.gamestore.api.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {
    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Producto obtener(String id) {
        return repository.findById(id).orElse(null);
    }

    public Producto guardar(Producto producto) {
        producto.setId(producto.getId().trim());
        producto.setNombre(producto.getNombre().trim());
        return repository.save(producto);
    }

    public Producto actualizar(String id, Producto producto) {
        Producto existente = obtener(id);
        if (existente == null) return null;
        existente.setNombre(producto.getNombre());
        existente.setDescripcion(producto.getDescripcion());
        existente.setPrecio(producto.getPrecio());
        existente.setPlataforma(producto.getPlataforma());
        existente.setStock(producto.getStock());
        existente.setStockCritico(producto.getStockCritico());
        existente.setGenero(producto.getGenero());
        existente.setImagen(producto.getImagen());
        return guardar(existente);
    }

    public boolean eliminar(String id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }
}
