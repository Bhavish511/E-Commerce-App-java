package com.bhavish.SpringEcom.controller;

import com.bhavish.SpringEcom.model.Product;
import com.bhavish.SpringEcom.service.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    private productService service;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts(){
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.ACCEPTED);
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable("id") int id){

        Product product = service.getProductById(id);
        if (product.getId() > 0){
            return new ResponseEntity<>(product,HttpStatus.ACCEPTED);
        }
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart("product") Product product, @RequestPart("imageFile") MultipartFile imageFile){
        Product product1 = null;
        try {
            product1 = service.addOrUpdateProduct(product,imageFile);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(product1,HttpStatus.CREATED);
    }

    @GetMapping("product/{productId}/image")
    public ResponseEntity<byte []> getImageByProductId(@PathVariable int productId){
        Product product = service.getProductById(productId);
        if (product.getId() > 0){
            return new ResponseEntity<>(product.getImageData(),HttpStatus.OK);
        }
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("product/update/{id}")
    public ResponseEntity<String> updateProduct(@RequestPart("product") Product product, @RequestPart("imageFile") MultipartFile imageFile){
        Product updatedProduct = null;
        try {
            updatedProduct = service.addOrUpdateProduct(product,imageFile);
            return new ResponseEntity<>("Updated",HttpStatus.OK);
        }
        catch (IOException e)
        {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable("id") int id){
        Product product = service.getProductById(id);
        if (product != null){
            service.deleteProduct(id);
            return new ResponseEntity<>("Deleted Successfully",HttpStatus.OK);
        }
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/product/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam("keyword") String keyword)
    {
        List<Product> products = service.searchProducts(keyword);
        System.out.println(keyword);
        if (products != null){
            return new ResponseEntity<>(products, HttpStatus.OK);
        }
//        else
//            return new ResponseEntity<>(,HttpStatus.NOT_FOUND);
        return null;
    }
}
