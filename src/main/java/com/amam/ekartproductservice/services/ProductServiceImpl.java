package com.amam.ekartproductservice.services;

import com.amam.ekartproductservice.dto.ProductDTO;
import com.amam.ekartproductservice.entity.Product;
import com.amam.ekartproductservice.execption.CustomProductExecption;
import com.amam.ekartproductservice.repo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductServiceImpl implements   ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public String createProduct(ProductDTO productDTO) throws CustomProductExecption {

        Integer productID = null;

            Optional<Product> productobj =  productRepository.findByName(productDTO.getName());

            if(productobj.isPresent()){

                throw  new CustomProductExecption("this product is already present, please try the diffrent one");
            }

            Product product = new Product();

            product.setName(productDTO.getName());
            product.setBrand(productDTO.getBrand());
            product.setCategory(productDTO.getCategory());
            product.setPrice(productDTO.getPrice());
            product.setAvailableQuantity(productDTO.getAvailableQuantity());
            product.setDescription(productDTO.getDescription());

            productRepository.save(product);

             productID = product.getProductId();


        return "you product hass benn successfully inserted, and this is your product ID " + productID;
    }

    @Override
    public List<ProductDTO> getAllProducts() throws CustomProductExecption {

      List<Product> productsobj =  productRepository.findAll();
      if(productsobj.isEmpty()){
          throw new CustomProductExecption("ther is no product in the Cart");
      }

      List<ProductDTO> newListProduct = new ArrayList<ProductDTO>();

      for (Product product : productsobj){

          ProductDTO productDTO = new ProductDTO();

          productDTO.setProductId(product.getProductId());
          productDTO.setName(product.getName());
          productDTO.setBrand(product.getBrand());
          productDTO.setCategory(product.getCategory());
          productDTO.setDescription(product.getDescription());
          productDTO.setAvailableQuantity(product.getAvailableQuantity());
          productDTO.setQuantity(product.getAvailableQuantity());
          productDTO.setPrice(product.getPrice());

         newListProduct.add(productDTO);
      }
        return newListProduct;
    }

    @Override
    public ProductDTO getProductById(Integer productId) throws CustomProductExecption {
        Optional<Product> productobj = productRepository.findById(productId);

        Product product = productobj.orElseThrow(()-> new CustomProductExecption("Producr does not exist by this id please try with diffrent id"));

        ProductDTO dto = new ProductDTO();

        dto.setName(product.getName());
        dto.setBrand(product.getBrand());
        dto.setCategory(product.getCategory());
        dto.setDescription(product.getDescription());
        dto.setAvailableQuantity(product.getAvailableQuantity());
        dto.setProductId(product.getProductId());
        dto.setPrice(product.getPrice());

        return dto;

    }

    @Override
    public void reduceAvailableQuantity(Integer productId, Integer quantity) throws CustomProductExecption {

        Optional<Product> prodobj =  productRepository.findById(productId);

        Product product = prodobj.orElseThrow(()-> new CustomProductExecption("the product is not found , please try with the diffrent id"));

        if(quantity <= product.getAvailableQuantity()) {
            product.setAvailableQuantity(product.getAvailableQuantity() - quantity);
            productRepository.save(product);
        }else {
            throw new CustomProductExecption("the Max quantity you can order for the product is  " + product.getAvailableQuantity());
        }

    }


}
