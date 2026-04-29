package com.example.it210demouploaddataaws.controller;

import com.example.it210demouploaddataaws.model.Book;
import com.example.it210demouploaddataaws.service.IBookService;
import com.example.it210demouploaddataaws.service.upload.UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.Banner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequiredArgsConstructor
@RequestMapping
public class BookController {
    private final IBookService bookService;

    @GetMapping
    public String booklist(
            @RequestParam(name = "search", required = false) String search,
            @PageableDefault(page = 0, size = 3, sort = "id", direction = Sort.Direction.ASC)Pageable pageable,
            Model model
            ){
        Page<Book> books = bookService.findAll(pageable, search);

        model.addAttribute("page", books.getNumber());
        model.addAttribute("totalPages", books.getTotalPages());
        model.addAttribute("books", books.getContent());
        model.addAttribute("search", search);
        model.addAttribute("pageSize", pageable.getPageSize());
        return "list";
    }


}
