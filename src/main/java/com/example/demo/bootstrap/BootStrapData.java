package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


import java.util.List;
import java.util.Optional;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;



/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Get the count of parts and products
        long partsCount = outsourcedPartRepository.count(); // count of parts
        long productsCount = productRepository.count(); // count of products

        // Check if both parts and products counts are zero
        if (partsCount == 0 && productsCount == 0) {
            Set<String> addedParts = new HashSet<>();
            Set<String> addedProducts = new HashSet<>();

            if (!addedParts.contains("Wax")) {
                OutsourcedPart op1 = new OutsourcedPart();
                op1.setCompanyName("Wax Depot");
                op1.setName("Wax");
                op1.setInv(10);
                op1.setPrice(10.00);
                op1.setMinInv(1);
                op1.setMaxInv(200);
                outsourcedPartRepository.save(op1);
                addedParts.add("Wax");
            } else {
                createPartMultiPack("Wax");
            }

            if (!addedParts.contains("Lavender Oil")) {
                OutsourcedPart op2 = new OutsourcedPart();
                op2.setCompanyName("Essential Oil Depot");
                op2.setName("Lavender Oil");
                op2.setInv(20);
                op2.setPrice(5.00);
                op2.setMinInv(1);
                op2.setMaxInv(200);
                outsourcedPartRepository.save(op2);
                addedParts.add("Lavender Oil");
            } else {
                createPartMultiPack("Lavender Oil");
            }

            if (!addedParts.contains("Sandalwood Oil")) {
                OutsourcedPart op3 = new OutsourcedPart();
                op3.setCompanyName("Essential Oil Depot");
                op3.setName("Sandalwood Oil");
                op3.setInv(20);
                op3.setPrice(5.00);
                op3.setMinInv(1);
                op3.setMaxInv(200);
                outsourcedPartRepository.save(op3);
                addedParts.add("Sandalwood Oil");
            } else {
                createPartMultiPack("Sandalwood Oil");
            }

            if (!addedParts.contains("Incense")) {
                OutsourcedPart op4 = new OutsourcedPart();
                op4.setCompanyName("Incense Depot");
                op4.setName("Incense");
                op4.setInv(20);
                op4.setPrice(2.00);
                op4.setMinInv(1);
                op4.setMaxInv(200);
                outsourcedPartRepository.save(op4);
                addedParts.add("Incense");
                } else {
                createPartMultiPack("Incense");
            }
            if (!addedParts.contains("Air Freshener")) {
                OutsourcedPart op5 = new OutsourcedPart();
                op5.setCompanyName("Fresh Depot");
                op5.setName("Air Freshener");
                op5.setInv(20);
                op5.setPrice(3.00);
                op5.setMinInv(1);
                op5.setMaxInv(200);
                outsourcedPartRepository.save(op5);
                addedParts.add("Air Freshener");
                } else {
                    createPartMultiPack("Air Freshener");
            }
            List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for(OutsourcedPart part:outsourcedParts){
                System.out.println(part.getName()+" "+part.getCompanyName());
            }

            if (!addedProducts.contains("Candle Bundle")) {
                Product Candle_Bundle = new Product("Candle Bundle", 20.00, 10);
                productRepository.save(Candle_Bundle);
                addedProducts.add("Candle Bundle");
            } else {
                createProductMultiPack("Candle Bundle");
            }

            if (!addedProducts.contains("Incense Bundle")) {
                Product Incense_Bundle = new Product("Incense Bundle", 10.00, 8);
                productRepository.save(Incense_Bundle);
                addedProducts.add("Incense Bundle");
            } else {
                createProductMultiPack("Incense Bundle");
            }

            if (!addedProducts.contains("Air Freshener Bundle")) {
                Product Air_Freshener_Bundle = new Product("Air Freshener Bundle", 15.00, 10);
                productRepository.save(Air_Freshener_Bundle);
                addedProducts.add("Air Freshener Bundle");
            } else {
                createProductMultiPack("Air Freshener Bundle");
            }

            if (!addedProducts.contains("Gift Box")) {
                Product Gift_Box = new Product("Gift Box", 40.00, 5);
                productRepository.save(Gift_Box);
                addedProducts.add("Gift Box");
            } else {
                createProductMultiPack("Gift Box");
            }

            if (!addedProducts.contains("Best Sellers")) {
                Product Best_Sellers = new Product("Best Sellers", 50.00, 10);
                productRepository.save(Best_Sellers);
                addedProducts.add("Best Sellers");
            } else {
                createProductMultiPack("Best Sellers");
            }

        } else {
            System.out.println("Parts or products list is not empty ");
        }




        /*
        OutsourcedPart o= new OutsourcedPart();
        o.setCompanyName("Acme Manufacturing Co.");
        o.setName("out test");
        o.setInv(5);
        o.setPrice(20.0);
        o.setId(100L);
        outsourcedPartRepository.save(o);
        OutsourcedPart thePart=null;
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            if(part.getName().equals("out test"))thePart=part;
        }

        System.out.println(thePart.getCompanyName());
        */

/*
        Product bicycle= new Product("bicycle",100.0,15);
        Product unicycle= new Product("unicycle",100.0,15);
        productRepository.save(bicycle);
        productRepository.save(unicycle);
        */

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products" + productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts" + partRepository.count());
        System.out.println(partRepository.findAll());

    }
    private void createProductMultiPack(String productName) {
        // Create a new "multi-pack" product with a default price
        Product multiPackProduct = new Product(productName + " Multi-Pack", 25.00, 0); // Set a custom price for the multi-pack
        // Save the multi-pack product
        productRepository.save(multiPackProduct);
        // Log that a multi-pack was created
        System.out.println("Created multi-pack for product: " + productName);
    }

    private void createPartMultiPack(String partName) {
        // Create a new "multi-pack" part with a default price
        OutsourcedPart multiPackPart = new OutsourcedPart();
        multiPackPart.setName(partName + " Multi-Pack");
        multiPackPart.setPrice(15.00); // Set a custom price for the multi-pack

        // Save the multi-pack part
        outsourcedPartRepository.save(multiPackPart);
        // Log that a multi-pack part was created
        System.out.println("Created multi-pack for part: " + partName);
    }
}
