package org.generation.products.service;

import org.generation.products.model.Product;
import org.generation.products.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public Product update(Long id, Product nuevosDatos) {
        // 1. Buscamos el objeto existente. Si no existe, lanzamos una excepción.
        return productRepository.findById(id).map(productoExistente -> {

            // 2. Actualizamos solo los campos necesarios
            productoExistente.setName(nuevosDatos.getName());
            productoExistente.setDescription(nuevosDatos.getDescription());
            productoExistente.setPrice(nuevosDatos.getPrice());
            productoExistente.setStock(nuevosDatos.getStock());



            // 3. Guardamos los cambios
            return productRepository.save(productoExistente);

        }).orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }

    // LÓGICA PARA ELIMINAR (DELETE)
    public void delete(Long id) {
        // 1. Verificamos si existe antes de intentar borrar
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
        } else {
            throw new RuntimeException("No se puede eliminar: Producto no encontrado con ID: " + id);
        }
    }
}
