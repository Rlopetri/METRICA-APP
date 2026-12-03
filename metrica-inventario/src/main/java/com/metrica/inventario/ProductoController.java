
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
    public String listarProductos(Model model) {

        model.addAttribute("productos",
                productoService.listarProductos());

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
}
