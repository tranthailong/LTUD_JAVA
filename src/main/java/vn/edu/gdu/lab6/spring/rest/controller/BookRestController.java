package vn.edu.gdu.lab6.spring.rest.controller;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import vn.edu.gdu.lab6.spring.rest.dto.BookCreateDto;
import vn.edu.gdu.lab6.spring.rest.dto.BookResponseDto;
import vn.edu.gdu.lab6.spring.rest.entity.Book;
import vn.edu.gdu.lab6.spring.rest.exception.ResourceNotFoundException;
import vn.edu.gdu.lab6.spring.rest.mapper.BookMapper;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/api/books", produces = "application/json")
@CrossOrigin(origins = "*")
public class BookRestController {

    private final List<Book> mockDatabase = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    private final BookMapper bookMapper;

    public BookRestController(BookMapper bookMapper) {

        this.bookMapper = bookMapper;

        Book b1 = new Book();
        b1.setId(idGenerator.getAndIncrement());
        b1.setTitle("Spring Boot Start Here");
        b1.setAuthor("Laurentiu Spilca");
        b1.setIsbn("9781617298691");
        b1.setPrice(950000.0);
        b1.setInternalNotes("Giá mua sỉ: 35 USD. Kệ sách A-4.");
        b1.setCreatedAt(LocalDateTime.now());

        mockDatabase.add(b1);
    }

    // ==========================
    // GET ALL
    // ==========================

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> getAllBooks() {

        List<BookResponseDto> result = mockDatabase.stream()
                .map(bookMapper::toResponseDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    // ==========================
    // GET BY ID
    // ==========================

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable Long id) {

        Book book = mockDatabase.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy cuốn sách có ID: " + id));

        return ResponseEntity.ok(bookMapper.toResponseDto(book));
    }

    // ==========================
    // CREATE
    // ==========================

    @PostMapping(consumes = "application/json")
    public ResponseEntity<BookResponseDto> createBook(
            @Valid @RequestBody BookCreateDto createDto) {

        Book entity = bookMapper.toEntity(createDto);

        entity.setId(idGenerator.getAndIncrement());
        entity.setCreatedAt(LocalDateTime.now());
        entity.setInternalNotes("Sách mới tạo trực tiếp từ REST API");

        mockDatabase.add(entity);

        BookResponseDto response = bookMapper.toResponseDto(entity);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(location).body(response);
    }

    // ==========================
    // UPDATE
    // ==========================

    @PutMapping(path = "/{id}", consumes = "application/json")
    public ResponseEntity<BookResponseDto> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookCreateDto dto) {

        Book book = mockDatabase.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy ID sách: " + id));

        bookMapper.updateEntityFromDto(dto, book);

        book.setUpdatedAt(LocalDateTime.now());

        return ResponseEntity.ok(bookMapper.toResponseDto(book));
    }

    // ==========================
    // PATCH
    // ==========================

    @PatchMapping(path = "/{id}", consumes = "application/json")
    public ResponseEntity<BookResponseDto> partialUpdateBook(
            @PathVariable Long id,
            @RequestBody BookCreateDto dto) {

        Book book = mockDatabase.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy ID sách: " + id));

        if (dto.getTitle() != null)
            book.setTitle(dto.getTitle());

        if (dto.getAuthor() != null)
            book.setAuthor(dto.getAuthor());

        if (dto.getIsbn() != null)
            book.setIsbn(dto.getIsbn());

        if (dto.getPrice() != null)
            book.setPrice(dto.getPrice());

        book.setUpdatedAt(LocalDateTime.now());

        return ResponseEntity.ok(bookMapper.toResponseDto(book));
    }

    // ==========================
    // DELETE
    // ==========================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {

        Book book = mockDatabase.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy ID sách: " + id));

        mockDatabase.remove(book);

        return ResponseEntity.noContent().build();
    }

}