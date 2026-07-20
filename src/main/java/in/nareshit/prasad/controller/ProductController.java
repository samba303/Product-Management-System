package in.nareshit.prasad.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import in.nareshit.prasad.model.Product;
import in.nareshit.prasad.service.IProductService;

@Controller
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private IProductService service;

    // Register Page
    @GetMapping("/register")
    public String showReg() {
        return "ProductRegister";
    }

    // Save Product
    @PostMapping("/save")
    public String saveProduct(
            @ModelAttribute Product product,
            Model model) {

        Integer id = service.saveProduct(product);

        model.addAttribute(
                "message",
                "Product created with id " + id);

        return "ProductRegister";
    }

    // Pagination
    @GetMapping("/all")
    public String getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Page<Product> pageData =
                service.getAllProducts(PageRequest.of(page, 5));

        model.addAttribute("list", pageData.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageData.getTotalPages());

        return "ProductData";
    }

    // Delete
    @GetMapping("/delete")
    public String deleteProduct(
            @RequestParam("id") Integer id,
            Model model) {

        service.deleteProduct(id);

        return "redirect:/product/all";
    }

    // Edit Page
    @GetMapping("/edit")
    public String showEdit(
            @RequestParam("id") Integer id,
            Model model) {

        Optional<Product> opt =
                service.getOneProduct(id);

        if(opt.isPresent()) {
            model.addAttribute("product", opt.get());
        }

        return "ProductEdit";
    }

    // Update Product
    @PostMapping("/update")
    public String updateProduct(
            @ModelAttribute Product product,
            Model model) {

        service.updateProduct(product);

        return "redirect:/product/all";
    }

    // Search By ID
    @GetMapping("/search")
    public String searchProduct(
            @RequestParam Integer id,
            Model model) {

        Optional<Product> opt =
                service.getOneProduct(id);

        if(opt.isPresent()) {
            model.addAttribute("product", opt.get());
            return "ProductEdit";
        }

        model.addAttribute(
                "message",
                "Product Not Found");

        return "ProductData";
    }

    // Search By Code
    @GetMapping("/searchByCode")
    public String searchByCode(
            @RequestParam String prodCode,
            Model model) {

        Product product =
                service.getProductByCode(prodCode);

        if(product != null) {
            model.addAttribute("product", product);
            return "ProductEdit";
        }

        model.addAttribute(
                "message",
                "Product Not Found");

        return "ProductData";
    }

    // Sort Cost Ascending
    @GetMapping("/sortCostAsc")
    public String sortCostAsc(Model model) {

        List<Product> list =
                service.getAllProducts(
                        Sort.by("prodCost").ascending());

        model.addAttribute("list", list);

        return "ProductData";
    }

    // Sort Cost Descending
    @GetMapping("/sortCostDesc")
    public String sortCostDesc(Model model) {

        List<Product> list =
                service.getAllProducts(
                        Sort.by("prodCost").descending());

        model.addAttribute("list", list);

        return "ProductData";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalProducts",
                service.getTotalProducts());

        return "Dashboard";
    }
}