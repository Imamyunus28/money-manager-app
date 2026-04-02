package in.bushansirgur.moneymanager.controller;

import in.bushansirgur.moneymanager.config.TestSecurityConfig;import in.bushansirgur.moneymanager.service.ExcelService;
import in.bushansirgur.moneymanager.service.ExpenseService;
import in.bushansirgur.moneymanager.service.IncomeService;
import in.bushansirgur.moneymanager.service.AppUserDetailsService;
import in.bushansirgur.moneymanager.util.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        value = ExcelController.class,
        excludeAutoConfiguration = {
            org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration.class
        }
)
@Import(TestSecurityConfig.class)
class ExcelControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ExcelService excelService;

    @MockitoBean
    private IncomeService incomeService;

    @MockitoBean
    private ExpenseService expenseService;

    @MockitoBean
    private JwtUtil jwtUtil;

    @MockitoBean
    private AppUserDetailsService appUserDetailsService;

    @Test
    @WithMockUser
    void downloadIncomeExcel_ShouldReturnExcelFile() throws Exception {
        doNothing().when(excelService).writeIncomesToExcel(any(), anyList());

        mockMvc.perform(get("/excel/download/income"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .andExpect(header().string("Content-Disposition", "attachment; filename=income.xlsx"));
    }

    @Test
    @WithMockUser
    void downloadExpenseExcel_ShouldReturnExcelFile() throws Exception {
        doNothing().when(excelService).writeExpensesToExcel(any(), anyList());

        mockMvc.perform(get("/excel/download/expense"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .andExpect(header().string("Content-Disposition", "attachment; filename=expense.xlsx"));
    }

    @Test
    void downloadIncomeExcel_ShouldBeUnauthorized_WhenNoAuthentication() throws Exception {
        mockMvc.perform(get("/excel/download/income")).andExpect(status().isUnauthorized());
    }

    @Test
    void downloadExpenseExcel_ShouldBeUnauthorized_WhenNoAuthentication() throws Exception {
        mockMvc.perform(get("/excel/download/expense")).andExpect(status().isUnauthorized());
    }
}
