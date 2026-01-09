package pl.edu.vistula.firstrestapispring.product.api.response;

import pl.edu.vistula.firstrestapispring.product.api.request.ProductRequest;
import pl.edu.vistula.firstrestapispring.product.repository.ProductRepository;

public class ProductResponse {

    private final Long id;

    private final String name;

    public ProductResponse(Long id, String name){
        this.id = id;
        this.name = name;

    }

    public String getName() {return name;}

}
