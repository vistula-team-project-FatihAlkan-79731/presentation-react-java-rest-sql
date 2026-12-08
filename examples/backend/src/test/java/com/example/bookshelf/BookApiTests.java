package com.example.bookshelf;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** REST API tests for /api/books. Each test is rolled back, so the demo data stays the same. */
@SpringBootTest
@Transactional
class BookApiTests {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mvc;

    @BeforeEach
    void setup() {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void listsAllBooksWithCategoryNames() throws Exception {
        mvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(13)))
                .andExpect(jsonPath("$[0].categoryName").exists());
    }

    @Test
    void filtersByCategory() throws Exception {
        mvc.perform(get("/api/books").param("categoryId", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)))
                .andExpect(jsonPath("$[*].categoryName", everyItem(is("Science Fiction"))));
    }

    @Test
    void searchesTitleAndAuthorCaseInsensitive() throws Exception {
        mvc.perform(get("/api/books").param("q", "LEM"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void combinesCategoryAndTextFilter() throws Exception {
        mvc.perform(get("/api/books").param("categoryId", "2").param("q", "dune"))
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].title").value("Dune"));
    }

    @Test
    void returnsOneBook() throws Exception {
        mvc.perform(get("/api/books/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Solaris"))
                .andExpect(jsonPath("$.categoryName").value("Science Fiction"));
    }

    @Test
    void returns404ForMissingBook() throws Exception {
        mvc.perform(get("/api/books/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Book 999 was not found"));
    }

    @Test
    void returns400ForNonNumericId() throws Exception {
        mvc.perform(get("/api/books/abc")).andExpect(status().isBadRequest());
    }

    @Test
    void createsBook() throws Exception {
        String json = """
                {"title": "Foundation", "author": "Isaac Asimov", "publicationYear": 1951, "pages": 255, "categoryId": 2}
                """;
        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.categoryName").value("Science Fiction"));
    }

    @Test
    void rejectsInvalidBookWithFieldErrors() throws Exception {
        String json = """
                {"title": "", "author": "X", "publicationYear": 3000, "pages": -5}
                """;
        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.title").value("Title is required"))
                .andExpect(jsonPath("$.fieldErrors.publicationYear").exists())
                .andExpect(jsonPath("$.fieldErrors.pages").exists())
                .andExpect(jsonPath("$.fieldErrors.categoryId").value("Category is required"));
    }

    @Test
    void returns404ForUnknownCategory() throws Exception {
        String json = """
                {"title": "Test", "author": "Test", "categoryId": 999}
                """;
        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isNotFound());
    }

    @Test
    void rejectsBrokenJson() throws Exception {
        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content("{\"title\":"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updatesBookIncludingCategory() throws Exception {
        String json = """
                {"title": "Solaris", "author": "Stanislaw Lem", "publicationYear": 1961, "pages": 204, "categoryId": 4}
                """;
        mvc.perform(put("/api/books/5").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryName").value("Fantasy"));
    }

    @Test
    void deletesBook() throws Exception {
        mvc.perform(delete("/api/books/5")).andExpect(status().isNoContent());
        mvc.perform(get("/api/books/5")).andExpect(status().isNotFound());
    }

    @Test
    void infoContainsBothStudentIds() throws Exception {
        mvc.perform(get("/api/info"))
                .andExpect(jsonPath("$.studentIds[0]").value("79731"))
                .andExpect(jsonPath("$.studentIds[1]").value("79879"));
    }
}
