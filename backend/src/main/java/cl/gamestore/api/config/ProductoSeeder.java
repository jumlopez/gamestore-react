package cl.gamestore.api.config;

import cl.gamestore.api.model.Producto;
import cl.gamestore.api.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ProductoSeeder implements CommandLineRunner {
    private final ProductoRepository repository;

    public ProductoSeeder(ProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        guardar("p1", "Elden Ring", "RPG de acción en un mundo abierto.", 39990, "ps5", 12, 3, "RPG de acción", "img/elden-ring.jpg");
        guardar("p2", "Grand Theft Auto V Enhanced", "Acción y mundo abierto.", 29990, "pc", 12, 3, "Acción", "img/GTA-5.jpg");
        guardar("p3", "Marvel Spider-Man 2", "Aventura con Peter Parker y Miles Morales.", 54990, "ps5", 0, 3, "Aventura", "img/spiderman.jpg");
        guardar("p4", "Donkey Kong Country Returns HD", "Aventura de plataformas.", 0, "switch", 15, 3, "Plataformas", "img/DKKCountry.png");
        guardar("p5", "Baldur's Gate 3", "RPG en los Reinos Olvidados.", 27990, "pc", 2, 3, "RPG de acción", "img/baldur.jpg");
        guardar("p12", "Cyberpunk 2077", "RPG futurista en Night City.", 49990, "xbox", 4, 3, "RPG de acción", "img/cyberpunk2077.jpg");
    }

    private void guardar(String id, String nombre, String descripcion, double precio,
                         String plataforma, int stock, int stockCritico, String genero, String imagen) {
        Producto producto = new Producto();
        producto.setId(id);
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setPlataforma(plataforma);
        producto.setStock(stock);
        producto.setStockCritico(stockCritico);
        producto.setGenero(genero);
        producto.setImagen(imagen);
        repository.save(producto);
    }
}
