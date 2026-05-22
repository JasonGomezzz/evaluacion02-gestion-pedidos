package com.tecsup.gestionpedidos.config;

import com.tecsup.gestionpedidos.model.Categoria;
import com.tecsup.gestionpedidos.model.Cliente;
import com.tecsup.gestionpedidos.model.Producto;
import com.tecsup.gestionpedidos.repository.CategoriaRepository;
import com.tecsup.gestionpedidos.repository.ClienteRepository;
import com.tecsup.gestionpedidos.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public void run(String... args) throws Exception {

        if (clienteRepository.count() == 0) {
            Cliente c1 = new Cliente();
            c1.setNombres("Juan");
            c1.setApellidos("Perez");
            c1.setCorreo("juan@gmail.com");
            c1.setTelefono("999111222");
            c1.setDireccion("Av. Lima 123");
            clienteRepository.save(c1);

            Cliente c2 = new Cliente();
            c2.setNombres("Maria");
            c2.setApellidos("Lopez");
            c2.setCorreo("maria@gmail.com");
            c2.setTelefono("999333444");
            c2.setDireccion("Jr. Cusco 456");
            clienteRepository.save(c2);
        }

        if (categoriaRepository.count() == 0) {
            Categoria cat1 = new Categoria();
            cat1.setNombre("Electrónica");
            categoriaRepository.save(cat1);

            Categoria cat2 = new Categoria();
            cat2.setNombre("Alimentos");
            categoriaRepository.save(cat2);
        }

        if (productoRepository.count() == 0) {
            Categoria cat1 = categoriaRepository.findById(1L).orElse(null);
            Categoria cat2 = categoriaRepository.findById(2L).orElse(null);

            Producto p1 = new Producto();
            p1.setNombre("Laptop");
            p1.setDescripcion("Laptop 15 pulgadas");
            p1.setPrecio(2500.0);
            p1.setStock(10);
            p1.setCategoria(cat1);
            productoRepository.save(p1);

            Producto p2 = new Producto();
            p2.setNombre("Arroz");
            p2.setDescripcion("Arroz extra 5kg");
            p2.setPrecio(25.0);
            p2.setStock(100);
            p2.setCategoria(cat2);
            productoRepository.save(p2);
        }
    }
}