package com.metrica.inventario;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public List<Producto> buscarProductos(
            String busqueda, String categoria) {

        String textoBusqueda = busqueda == null
                ? "" : busqueda.trim();

        String filtroCategoria = categoria == null
                ? "" : categoria.trim();

        return productoRepository.buscarProductos(
                textoBusqueda, filtroCategoria);
    }

    public Producto guardarProducto(Producto producto) {

        if (productoRepository.existsByCodigo(producto.getCodigo())) {
            throw new IllegalArgumentException(
                    "Ya existe un producto con ese código");
        }

        return productoRepository.save(producto);
    }

    public Producto buscarProducto(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Producto no encontrado"));
    }

    public Producto actualizarProducto(Long id, Producto producto) {

        Producto productoExistente = buscarProducto(id);

        if (productoRepository.existsByCodigoAndIdNot(
                producto.getCodigo(), id)) {

            throw new IllegalArgumentException(
                    "Ya existe otro producto con ese código");
        }

        productoExistente.setCodigo(producto.getCodigo());
        productoExistente.setNombre(producto.getNombre());
        productoExistente.setCategoria(producto.getCategoria());

        return productoRepository.save(productoExistente);
    }
}
