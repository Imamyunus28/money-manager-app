package in.bushansirgur.moneymanager.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.bushansirgur.moneymanager.config.TestSecurityConfig;
import in.bushansirgur.moneymanager.dto.CategoryDTO;import in.bushansirgur.moneymanager.service.AppUserDetailsService;
import in.bushansirgur.moneymanager.service.CategoryService;
import in.bushansirgur.moneymanager.util.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        value = CategoryController.class,
        excludeAutoConfiguration = {
            org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration.class
        }
)
@Import(TestSecurityConfig.class)
class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CategoryService categoryService;

    @MockitoBean
    private JwtUtil jwtUtil;

    @MockitoBean
    private AppUserDetailsService appUserDetailsService;

    private CategoryDTO categoryDTO;

    @BeforeEach
    void setUp() {
        categoryDTO = CategoryDTO.builder()
                .id(1L).name("Food & Dining").type("expense").icon("fa-utensils").build();
    }

    @Test
    @WithMockUser
    void saveCategory_ShouldReturnCreatedCategory() throws Exception {
        when(categoryService.saveCategory(any(CategoryDTO.class))).thenReturn(categoryDTO);

        mockMvc.perform(post("/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(categoryDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Food & Dining"));
    }

    @Test
    @WithMockUser
    void getCategories_ShouldReturnListOfCategories() throws Exception {
        CategoryDTO cat2 = CategoryDTO.builder().id(2L).name("Salary").type("income").build();
        when(categoryService.getCategoriesForCurrentUser()).thenReturn(Arrays.asList(categoryDTO, cat2));

        mockMvc.perform(get("/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name").value("Food & Dining"))
                .andExpect(jsonPath("$[1].name").value("Salary"));
    }

    @Test
    @WithMockUser
    void getCategoriesByType_ShouldReturnFilteredCategories() throws Exception {
        when(categoryService.getCategoriesByTypeForCurrentUser("expense")).thenReturn(List.of(categoryDTO));

        mockMvc.perform(get("/categories/expense"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Food & Dining"));
    }

    @Test
    @WithMockUser
    void updateCategory_ShouldReturnUpdatedCategory() throws Exception {
        CategoryDTO updated = CategoryDTO.builder().id(1L).name("Groceries").type("expense").build();
        when(categoryService.updateCategory(eq(1L), any(CategoryDTO.class))).thenReturn(updated);

        mockMvc.perform(put("/categories/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Groceries"));
    }

    @Test
    void endpoints_ShouldBeUnauthorized_WhenNoAuthentication() throws Exception {
        mockMvc.perform(post("/categories").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(categoryDTO))).andExpect(status().isUnauthorized());
        mockMvc.perform(get("/categories")).andExpect(status().isUnauthorized());
        mockMvc.perform(get("/categories/expense")).andExpect(status().isUnauthorized());
        mockMvc.perform(put("/categories/1").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(categoryDTO))).andExpect(status().isUnauthorized());
    }
}
