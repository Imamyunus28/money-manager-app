package in.bushansirgur.moneymanager.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.bushansirgur.moneymanager.config.TestSecurityConfig;
import in.bushansirgur.moneymanager.dto.ExpenseDTO;
import in.bushansirgur.moneymanager.dto.FilterDTO;
import in.bushansirgur.moneymanager.dto.IncomeDTO;import in.bushansirgur.moneymanager.service.ExpenseService;
import in.bushansirgur.moneymanager.service.IncomeService;
import in.bushansirgur.moneymanager.service.AppUserDetailsService;
import in.bushansirgur.moneymanager.util.JwtUtil;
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
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        value = FilterController.class,
        excludeAutoConfiguration = {
            org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration.class
        }
)
@Import(TestSecurityConfig.class)
class FilterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ExpenseService expenseService;

    @MockitoBean
    private IncomeService incomeService;

    @MockitoBean
    private JwtUtil jwtUtil;

    @MockitoBean
    private AppUserDetailsService appUserDetailsService;

    @Test
    @WithMockUser
    void filterTransactions_ShouldReturnFilteredIncomes_WhenTypeIsIncome() throws Exception {
        FilterDTO filter = new FilterDTO();
        filter.setType("income");
        filter.setStartDate(LocalDate.of(2023, 1, 1));
        filter.setEndDate(LocalDate.now());
        filter.setKeyword("salary");
        filter.setSortField("date");
        filter.setSortOrder("desc");

        when(incomeService.filterIncomes(any(), any(), anyString(), any()))
                .thenReturn(List.of(IncomeDTO.builder().id(1L).name("Salary").amount(BigDecimal.valueOf(1000)).build()));

        mockMvc.perform(post("/filter")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(filter)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Salary"));
    }

    @Test
    @WithMockUser
    void filterTransactions_ShouldReturnFilteredExpenses_WhenTypeIsExpense() throws Exception {
        FilterDTO filter = new FilterDTO();
        filter.setType("expense");

        when(expenseService.filterExpenses(any(), any(), anyString(), any()))
                .thenReturn(List.of(ExpenseDTO.builder().id(1L).name("Groceries").amount(BigDecimal.valueOf(100)).build()));

        mockMvc.perform(post("/filter")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(filter)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Groceries"));
    }

    @Test
    @WithMockUser
    void filterTransactions_ShouldReturnBadRequest_WhenTypeIsInvalid() throws Exception {
        FilterDTO filter = new FilterDTO();
        filter.setType("invalid");

        mockMvc.perform(post("/filter")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(filter)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Invalid type. Must be 'income' or 'expense'"));
    }

    @Test
    void filterTransactions_ShouldBeUnauthorized_WhenNoAuthentication() throws Exception {
        FilterDTO filter = new FilterDTO();
        filter.setType("income");

        mockMvc.perform(post("/filter")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(filter)))
                .andExpect(status().isUnauthorized());
    }
}
