package com.metrica.inventario;

import javax.persistence.*;
import java.util.Set;

@Entity
@Table(name = "productos")
public class Producto {

    private static final Set<String> CATEGORIAS_PERMITIDAS = Set.of(
            "Materiales",
            "Herramientas",
            "Equipos",
            "Mobiliario",
            "Otros"
    );

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String codigo;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String categoria;

    @Column(nullable = false)
    private int cantidad;

    public Producto() {
    }

    public Producto(String codigo, String nombre,
                    String categoria, int cantidad) {

        setCodigo(codigo);
        setNombre(nombre);
        setCategoria(categoria);
        setCantidad(cantidad);
    }

    public Long getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "El código es obligatorio");
        }
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre es obligatorio");
        }
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {

        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException(
                    "La categoría es obligatoria");
        }

        categoria = categoria.trim();

        if (!CATEGORIAS_PERMITIDAS.contains(categoria)) {
            throw new IllegalArgumentException(
                    "La categoría seleccionada no es válida");
        }

        this.categoria = categoria;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException(
                    "La cantidad no puede ser negativa");
        }
        this.cantidad = cantidad;
    }
}
