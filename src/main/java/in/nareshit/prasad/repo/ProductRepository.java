package in.nareshit.prasad.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.nareshit.prasad.model.Product;

public interface ProductRepository 
	extends JpaRepository<Product, Integer>
{

	Product findByProdCode(String prodCode);
}
