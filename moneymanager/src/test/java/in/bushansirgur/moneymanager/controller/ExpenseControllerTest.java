package in.bushansirgur.moneymanager.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.bushansirgur.moneymanager.config.TestSecurityConfig;
import in.bushansirgur.moneymanager.dto.ExpenseDTO;import in.bushansirgur.moneymanager.service.ExpenseService;
import in.bushansirgur.moneymanager.service.AppUserDetailsService;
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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        value = ExpenseController.class,
        excludeAutoConfiguration = {
            org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration.class
        }
)
@Import(TestSecurityConfig.class)
class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ExpenseService expenseService;

    @MockitoBean
    private JwtUtil jwtUtil;

    @MockitoBean
    private AppUserDetailsService appUserDetailsService;

    private ExpenseDTO expenseDTO;

    @BeforeEach
    void setUp() {
        expenseDTO = ExpenseDTO.builder()
                .id(1L).name("Groceries").icon("fa-shopping-cart")
                .categoryName("Food").categoryId(1L)
                .amount(BigDecimal.valueOf(100.00)).date(LocalDate.now()).build();
    }

    @Test
    @WithMockUser
    void addExpense_ShouldReturnCreatedExpense() throws Exception {
        when(expenseService.addExpense(any(ExpenseDTO.class))).thenReturn(expenseDTO);

        mockMvc.perform(post("/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(expenseDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Groceries"))
                .andExpect(jsonPath("$.amount").value(100.00));
    }

    @Test
    @WithMockUser
    void getExpenses_ShouldReturnListOfExpenses() throws Exception {
        ExpenseDTO e2 = ExpenseDTO.builder().id(2L).name("Gas").build();
        when(expenseService.getCurrentMonthExpensesForCurrentUser()).thenReturn(Arrays.asList(expenseDTO, e2));

        mockMvc.perform(get("/expenses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name").value("Groceries"))
                .andExpect(jsonPath("$[1].name").value("Gas"));
    }

    @Test
    @WithMockUser
    void deleteExpense_ShouldReturnNoContent() throws Exception {
        doNothing().when(expenseService).deleteExpense(1L);
        mockMvc.perform(delete("/expenses/1")).andExpect(status().isNoContent());
    }

    @Test
    void endpoints_ShouldBeUnauthorized_WhenNoAuthentication() throws Exception {
        mockMvc.perform(post("/expenses").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(expenseDTO))).andExpect(status().isUnauthorized());
        mockMvc.perform(get("/expenses")).andExpect(status().isUnauthorized());
        mockMvc.perform(delete("/expenses/1")).andExpect(status().isUnauthorized());
    }
}
