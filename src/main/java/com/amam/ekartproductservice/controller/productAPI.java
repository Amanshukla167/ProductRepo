package com.amam.ekartproductservice.controller;

import com.amam.ekartproductservice.dto.ProductDTO;
import com.amam.ekartproductservice.execption.CustomProductExecption;
import com.amam.ekartproductservice.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/Product")
public class productAPI {

    @Autowired
    private ProductService productService;

    @PostMapping(value = "/CreateProduct")
    public ResponseEntity<String>createProduct(@RequestBody ProductDTO productDTO)throws CustomProductExecption {

      String message =  productService.createProduct(productDTO) ;

      return  new ResponseEntity<String>(message , HttpStatus.CREATED);

    }

    @GetMapping(value = "/getAllProductDetails")
    public ResponseEntity <List<ProductDTO>> getAllProducts() throws CustomProductExecption {

       List<ProductDTO> productDTOS = productService.getAllProducts();

       return  new ResponseEntity<List<ProductDTO>>(productDTOS , HttpStatus.OK);
    }


    @GetMapping(value = "/productById/{productId}")
    public ResponseEntity<ProductDTO>getProductById(@PathVariable Integer productId) throws CustomProductExecption{

        ProductDTO  product = productService.getProductById(productId);

        return new ResponseEntity<ProductDTO>(product , HttpStatus.OK);
    }


    @PutMapping(value = "/updateQuantity/{productId}")
    public ResponseEntity<String>reduceAvailableQuantity(@PathVariable Integer productId, @RequestBody Integer quantity) throws CustomProductExecption{

        productService.reduceAvailableQuantity(productId, quantity);

        String msg = "your quantity has been updated";

        return new ResponseEntity<String>(msg, HttpStatus.OK);
    }

}
