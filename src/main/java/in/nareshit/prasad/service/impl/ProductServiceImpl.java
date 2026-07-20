package in.nareshit.prasad.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.nareshit.prasad.model.Product;
import in.nareshit.prasad.repo.ProductRepository;
import in.nareshit.prasad.service.IProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service //calc+ opr/Tx Management
public class ProductServiceImpl implements IProductService {

	@Autowired
	private ProductRepository repo;
	
	@Override
	public Page<Product> getAllProducts(Pageable pageable) {
	    return repo.findAll(pageable);
	}
	
	@Override
	public Product getProductByCode(String prodCode) {
	    return repo.findByProdCode(prodCode);
	}

	@Override
	public List<Product> getAllProducts(Sort sort) {
	    return repo.findAll(sort);
	}
	
	@Override
	public long getTotalProducts() {
	    return repo.count();
	}
	
	public Integer saveProduct(Product p) {
		//calculation
		p = repo.save(p);
		return p.getProdId();
	}

	public void updateProduct(Product p) {
		//is exist then update
		repo.save(p);
	}

	public void deleteProduct(Integer id) {
		repo.deleteById(id);
	}

	public Optional<Product> getOneProduct(Integer id) {
		Optional<Product> opt = repo.findById(id);
		return opt;
	}

	public List<Product> getAllProducts() {
		List<Product> list = repo.findAll();
		return list;
	}

}
