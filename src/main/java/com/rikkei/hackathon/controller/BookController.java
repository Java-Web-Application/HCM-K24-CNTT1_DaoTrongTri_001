package com.rikkei.hackathon.controller;

import com.rikkei.hackathon.dto.BookDto;
import com.rikkei.hackathon.model.Book;
import com.rikkei.hackathon.repository.BookRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.FileCopyUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookRepository bookRepository;

    @GetMapping("")
    public String list(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("books", bookRepository.search(keyword));
        return "book-list";
    }

    @GetMapping("/add")
    public String showAdd(Model model) {
        model.addAttribute("bookDto", new BookDto());
        return "book-form";
    }

    @GetMapping("/edit/{id}")
    public String showEdit(@PathVariable("id") Long id, Model model) {
        Book book = bookRepository.findById(id);

        BookDto dto = new BookDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setQuantity(book.getQuantity());
        dto.setCurrentImage(book.getCoverImage());

        model.addAttribute("bookDto", dto);
        return "book-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("bookDto") BookDto dto, BindingResult result) {
        if (result.hasErrors()){
            return "book-form";
        }

        String fileName = dto.getCurrentImage();
        if (dto.getImageFile() != null && !dto.getImageFile().isEmpty()) {
            String upload = System.getProperty("user.home") + "/Documents/Image/";
            fileName = dto.getImageFile().getOriginalFilename();
            try {
                File up = new File(upload);
                if (!up.exists()){
                    up.mkdirs();
                }
                FileCopyUtils.copy(dto.getImageFile().getBytes(), new File(upload + fileName));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        Book book = new Book();
        book.setId(dto.getId());
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setQuantity(dto.getQuantity());
        book.setCoverImage(fileName);
        bookRepository.save(book);

        return "redirect:/books";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        bookRepository.delete(id);
        return "redirect:/books";
    }
}