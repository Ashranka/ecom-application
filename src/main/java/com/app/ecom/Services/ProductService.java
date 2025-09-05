package com.app.ecom.Services;

import com.app.ecom.Dtos.ProductRequest;
import com.app.ecom.Dtos.ProductResponse;
import com.app.ecom.Model.Product;
import com.app.ecom.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService
{
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductResponse createProduct (ProductRequest productRequest)
    {
        var product = new Product();
        updateProductFromRequest(product, productRequest);
        Product savedProduct = productRepository.save(product);
        return mapToProductResponse(savedProduct);

    }

    // Convierte Product a ProductResponse
    private ProductResponse mapToProductResponse(Product product)
    {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setStockQuantity(product.getStockQuantity());
        response.setCategory(product.getCategory());
        response.setImageUrl(product.getImageUrl());
        response.setActive(product.getActive());
        return response;
    }

    // Actualiza Product con datos de ProductRequest
    private void updateProductFromRequest(Product product, ProductRequest productRequest)
    {
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setStockQuantity(productRequest.getStockQuantity());
        product.setCategory(productRequest.getCategory());
        product.setImageUrl(productRequest.getImageUrl());

//        // Si active no viene en el request, establecer por defecto como true
//        if (productRequest.getActive() != null) {
//            product.setActive(productRequest.getActive());
//        } else {
//            product.setActive(true);  // Por defecto activo
//        }
    }

    public ProductResponse updateProduct(Long id, ProductRequest productRequest) {
        if (productRepository.existsById(id)) {
            Product product = productRepository.getOne(id);
            updateProductFromRequest(product, productRequest);
            Product savedProduct = productRepository.save(product);
            return mapToProductResponse(savedProduct);
        }

//        // Tambien puede ser
//        productRepository.findById(id)
//                .map(x ->{
//                    updateProductFromRequest(x, productRequest);
//                    return productRepository.save(x);
//                })
//                .orElseThrow(() -> new RuntimeException("Product with id " + id + " not found"));
        return null;
    }

    public List<ProductResponse> getAllProducts(){
        return productRepository.findByActiveTrue().stream()
                .map(this::mapToProductResponse).collect(Collectors.toList());
    }

    public boolean deleteProduct(long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product with id " + id + " not found"));
        //productRepository.deleteById(id);
        product.setActive(false);
        productRepository.save(product);
        return true;
    }

    public List<ProductResponse> searchProduct(String key) {
        return productRepository.searchProducts(key).stream()
                .map(this::mapToProductResponse).collect(Collectors.toList());
    }
}
