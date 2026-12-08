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

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Transactional
class CategoryAndStatsApiTests {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mvc;

    @BeforeEach
    void setup() {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void listsCategoriesWithBookCountIncludingEmptyOne() throws Exception {
        mvc.perform(get("/api/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(5)))
                .andExpect(jsonPath("$[?(@.name == 'History')].bookCount").value(0))
                .andExpect(jsonPath("$[?(@.name == 'Novel')].bookCount").value(4));
    }

    @Test
    void createsCategory() throws Exception {
        mvc.perform(post("/api/categories").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\": \"Drama\", \"description\": \"Plays\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.bookCount").value(0));
    }

    @Test
    void rejectsDuplicateCategoryWith409() throws Exception {
        mvc.perform(post("/api/categories").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\": \"novel\"}"))
                .andExpect(status().isConflict());
    }

    @Test
    void cannotDeleteCategoryThatHasBooks() throws Exception {
        mvc.perform(delete("/api/categories/1"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("Category 'Novel' still has 4 book(s). Move or delete them first."));
    }

    @Test
    void deletesEmptyCategory() throws Exception {
        mvc.perform(delete("/api/categories/5")).andExpect(status().isNoContent());
    }

    @Test
    void statsAreCalculatedWithAggregates() throws Exception {
        mvc.perform(get("/api/stats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalBooks").value(13))
                .andExpect(jsonPath("$.totalCategories").value(5))
                .andExpect(jsonPath("$.totalPages").value(5014))
                .andExpect(jsonPath("$.booksPerCategory", hasSize(5)));
    }
}
