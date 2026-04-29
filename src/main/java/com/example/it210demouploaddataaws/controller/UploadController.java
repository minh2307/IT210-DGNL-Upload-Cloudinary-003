package com.example.it210demouploaddataaws.controller;

import com.example.it210demouploaddataaws.model.Book;
import com.example.it210demouploaddataaws.service.IBookService;
import com.example.it210demouploaddataaws.service.upload.UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("upload")
@RequiredArgsConstructor
public class UploadController {
    // 2. Upload anh len cloudDinary
    private final UploadService uploadService;
    private final IBookService bookService;

    @GetMapping
    public String form(Model model) {
        model.addAttribute("book", new Book());
        return "upload";
    }

    @PostMapping
    public String handleUpload(
            @ModelAttribute Book book,
            @RequestParam(name = "file") MultipartFile file,
            Model model
    ) {
        if (!file.isEmpty()) {
            String url = uploadService.uploadFile(file);
            book.setImg(url);
        }
        bookService.save(book);
        return "redirect:/";
    }
}
