package com.amam.ekartproductservice.services;

import com.amam.ekartproductservice.dto.ProductDTO;
import com.amam.ekartproductservice.execption.CustomProductExecption;

import java.util.List;

public interface ProductService {


    List<ProductDTO> getAllProducts() throws CustomProductExecption;

    ProductDTO getProductById(Integer productId) throws CustomProductExecption;

    void reduceAvailableQuantity(Integer productId, Integer quantity) throws CustomProductExecption;

    String createProduct(ProductDTO productDTO) throws  CustomProductExecption;


}
