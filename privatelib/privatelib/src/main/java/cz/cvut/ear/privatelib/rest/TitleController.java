package cz.cvut.ear.privatelib.rest;

import cz.cvut.ear.privatelib.model.Title;
import cz.cvut.ear.privatelib.service.TitleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/titles")
public class TitleController {
    private final TitleService titleService;

    @Autowired
    public TitleController(TitleService titleService) {
        this.titleService = titleService;
    }

    /**
     * Shows a certain title (book)
     * @param id id of title(book)
     * @return title(book)
     */
    @GetMapping(value = "/{id}")
    public Title getTitleById(@PathVariable Integer id) {
        final Title t = titleService.getEntityById(id);
        /*if (t == null) {
            throw NotFoundException.create("Product", id);
        } */
        return t;
    }

    /**
     * Add a new book to a library
     * @param title book to add
     * @return
     */
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/create")
    public ResponseEntity<Title> createTitle(@RequestBody Title title) {
        titleService.persist(title);
        return ResponseEntity.ok(title);
    }

    /**
     * Remove a book from the library
     * @param id id of book to remove
     * @return
     */
    @PreAuthorize("hasRole('LIBRARIAN')")
    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> removeTitleById(@PathVariable Integer id) {
        Title titleToDelete = titleService.getEntityById(id);
        if (titleToDelete == null) {
            return ResponseEntity.notFound().build();
        }
        titleService.remove(titleToDelete);
        return ResponseEntity.ok("Title removed successfully");
    }

    /*
    @GetMapping("/titles")
    public List<Title> getTitles() {
        return titleService.findAll();
    }
    */
}
