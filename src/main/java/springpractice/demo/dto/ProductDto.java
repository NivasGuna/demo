package springpractice.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {

    private int id;
    private String name;
    private String description;
    private String brand;
    private double price;
    private String category;
    private String releaseDate;
    private boolean productAvailable;
    private int stockQuantity;

}
