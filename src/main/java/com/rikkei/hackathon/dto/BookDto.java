package com.rikkei.hackathon.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

public class BookDto {
    private Long id;

    @NotBlank(message = "Vui long nhap tieu de")
    @Size(min = 3, max = 100, message = "Tieu de phai co tu 3 den 100 ki ty")
    private String title;


    @NotBlank(message = "Vui long nhap ten tac gia")
    private String author;


    @NotNull(message = "Vui long nhap so luong sach")
    @Min(value = 0, message = "So luong sach phai lon hon hoac bang 0")
    private Integer quantity;


    private MultipartFile imageFile;
    private String currentImage;

    public BookDto() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public MultipartFile getImageFile() {
        return imageFile;
    }

    public void setImageFile(MultipartFile imageFile) {
        this.imageFile = imageFile;
    }

    public String getCurrentImage() {
        return currentImage;
    }

    public void setCurrentImage(String currentImage) {
        this.currentImage = currentImage;
    }
}