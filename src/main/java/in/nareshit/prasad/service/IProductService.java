package in.nareshit.prasad.service;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import in.nareshit.prasad.model.Product;

import org.springframework.data.domain.Sort;

public interface IProductService {

	Integer saveProduct(Product p);
	void updateProduct(Product p);
	void deleteProduct(Integer id);
	
	Optional<Product> getOneProduct(Integer id);
	List<Product> getAllProducts();
	Page<Product> getAllProducts(Pageable pageable);
	Product getProductByCode(String prodCode);

	List<Product> getAllProducts(Sort sort);
	long getTotalProducts();
}

