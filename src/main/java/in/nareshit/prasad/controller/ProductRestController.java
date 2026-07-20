package in.nareshit.prasad.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import in.nareshit.prasad.model.Product;
import in.nareshit.prasad.service.IProductService;

@RestController
@RequestMapping("/api/products")
public class ProductRestController {

    @Autowired
    private IProductService service;

    // GET ALL
    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    // GET ONE
    @GetMapping("/{id}")
    public Product getOneProduct(@PathVariable Integer id) {
        return service.getOneProduct(id).orElse(null);
    }

    // SAVE
    @PostMapping
    public String saveProduct(@RequestBody Product product) {

        Integer id = service.saveProduct(product);

        return "Product Created With Id: " + id;
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateProduct(
            @PathVariable Integer id,
            @RequestBody Product product) {

        product.setProdId(id);

        service.updateProduct(product);

        return "Product Updated Successfully";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Integer id) {

        service.deleteProduct(id);

        return "Product Deleted Successfully";
    }
}
