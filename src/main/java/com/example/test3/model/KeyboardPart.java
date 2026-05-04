package com.example.test3.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "keyboard_part")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class KeyboardPart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 5, max = 100, message = "Tên linh kiện phải từ 5 - 100 ký tự")
    @Column(name = "part_name")
    private String partName;

    @NotBlank(message = "Nhà sản xuất không được để trống")
    @Column(name = "manufacturer")
    private String manufacturer;

    @Column(name = "price")
    private double price;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent(message = "Ngày phát hành phải là ngày hiện tại hoặc trong quá khứ")
    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(name = "part_image")
    private String partImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private ComponentCategory category;

    @Column(name = "in_stock")
    private boolean inStock;
}
