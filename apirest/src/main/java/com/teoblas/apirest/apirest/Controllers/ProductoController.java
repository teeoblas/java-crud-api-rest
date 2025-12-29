package com.teoblas.apirest.apirest.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.teoblas.apirest.apirest.Entities.Producto;
import com.teoblas.apirest.apirest.Repositories.ProductoRepository;

//barra productos pueda ser leida por un cliente 
@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    //get de los productos 
    @GetMapping
    public List<Producto> getAllProductos() {
        //trae todos los productos con el findAll
        return productoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Producto getProductoId(@PathVariable Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("no se encontro el producto con ID: " + id));
    }

    //para crear un producto nuevo
    @PostMapping
    public Producto createProducto(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }

    //para la edicion de un producto 
    @PutMapping("/{id}")
    public Producto updateProducto(@PathVariable Long id, @RequestBody Producto productoDetalles) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("no se encontro el producto con ID: " + id));

        //cambio nombre y precio por los nuevos 
        producto.setNombre(productoDetalles.getNombre());
        producto.setPrecio(productoDetalles.getPrecio());

        //save actualiza la db con los nuevos datos 
        return productoRepository.save(producto);
    }

    @DeleteMapping("/{id}")
    public String deleteProducto(@PathVariable Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("no se encontro el producto con ID: " + id));

        productoRepository.delete(producto);
        return "el producto con el ID: " + id + " fue eliminado correctamente";
    }
}
