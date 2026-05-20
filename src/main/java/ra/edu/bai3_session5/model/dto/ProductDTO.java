package ra.edu.bai3_session5.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductDTO {
    @NotBlank(message = "Tên sản phẩm không được phép để trống")
    private String name;

    @Min(value = 1, message = "Giá sản phẩm phải lớn hơn 0")
    private double price;
}
