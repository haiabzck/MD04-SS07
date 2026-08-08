package com.example.session07.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {
    //exercise 1
    @NotBlank(message = "Tên không được để trống")
    @Size(min = 5, max = 100 , message = "Tên phải có độ dài từ 5 đến 100 ký tự")
    private String fullName;
    @NotBlank(message = "Chuyên ngành không được để trống")
    private String major;

    //exercise 2
    @Min(value = 18, message = "Tuổi phải lớn hơn 18")
    private int age;
    @Min(value = 0, message = "GPA phải lớn hơn 0")
    @Max(value = 10, message = "GPA phải nhỏ hơn 10")
    private double gpa;

    //exercise 3
    @Pattern(regexp = "^SV\\d{4}$" , message = "Mã sinh viên phải bắt đầu bằng chữ 'SV', theo sau là 4 chữ số (Ví dụ: SV0001, SV9999)")
    private String studentCode;

    //exercise 5
    @Valid
    private ParentDTO parent;


}
