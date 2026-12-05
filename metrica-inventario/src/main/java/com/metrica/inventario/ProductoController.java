package com.metrica.inventario;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public String listarProductos(
            @RequestParam(value = "busqueda", defaultValue = "") String busqueda,
            @RequestParam(value = "categoria", defaultValue = "") String categoria,
            Model model) {

        model.addAttribute("productos",
                productoService.buscarProductos(busqueda, categoria));

        model.addAttribute("busqueda", busqueda);
        model.addAttribute("categoriaSeleccionada", categoria);

        return "productos";
    }

    @PostMapping("/guardar")
    public String guardarProducto(
            @RequestParam("codigo") String codigo,
            @RequestParam("nombre") String nombre,
            @RequestParam("categoria") String categoria,
            @RequestParam("cantidad") int cantidad,
            RedirectAttributes redirectAttributes) {

        try {

            Producto producto = new Producto(
                    codigo, nombre, categoria, cantidad);

            productoService.guardarProducto(producto);

            redirectAttributes.addFlashAttribute(
                    "mensaje", "Producto registrado correctamente");

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
        }

        return "redirect:/productos";
    }

    @GetMapping("/editar/{id}")
    public String editarProducto(
            @PathVariable("id") Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {

            model.addAttribute("productoEditar",
                    productoService.buscarProducto(id));

            model.addAttribute("productos",
                    productoService.listarProductos());

            model.addAttribute("busqueda", "");
            model.addAttribute("categoriaSeleccionada", "");

            return "productos";

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());

            return "redirect:/productos";
        }
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarProducto(
            @PathVariable("id") Long id,
            @RequestParam("codigo") String codigo,
            @RequestParam("nombre") String nombre,
            @RequestParam("categoria") String categoria,
            RedirectAttributes redirectAttributes) {

        try {

            Producto producto = new Producto(
                    codigo, nombre, categoria, 0);

            productoService.actualizarProducto(id, producto);

            redirectAttributes.addFlashAttribute(
                    "mensaje", "Producto actualizado correctamente");

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());
        }

        return "redirect:/productos";
    }
}
