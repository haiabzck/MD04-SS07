package com.example.session07.dto;

import com.example.session07.validation.ViettelPhone;
import jakarta.validation.constraints.*;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ParentDTO {
    //exercise 5
    @NotBlank(message = "Tên PH không được để trống")
    @Pattern(regexp = "^[A-ZÔ].*$", message = "Tên PH phải bắt đầu bằng chữ hoa")
    private String name;
    @Pattern(regexp = "^0\\d{9}$", message = "Số điện thoại phải bắt đầu bằng 0, có 10 chữ số")
    //exercise 6
    @ViettelPhone(message = "Số điện thoại phải là số điện thoại Viettel")
    private String phone;
}
