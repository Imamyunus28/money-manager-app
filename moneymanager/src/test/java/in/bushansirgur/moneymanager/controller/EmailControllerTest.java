package in.bushansirgur.moneymanager.controller;

import in.bushansirgur.moneymanager.config.TestSecurityConfig;import in.bushansirgur.moneymanager.service.*;
import in.bushansirgur.moneymanager.service.AppUserDetailsService;
import in.bushansirgur.moneymanager.util.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.io.ByteArrayOutputStream;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
        value = EmailController.class,
        excludeAutoConfiguration = {
            org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration.class
        }
)
@Import(TestSecurityConfig.class)
class EmailControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ExcelService excelService;

    @MockitoBean
    private IncomeService incomeService;

    @MockitoBean
    private ExpenseService expenseService;

    @MockitoBean
    private EmailService emailService;

    @MockitoBean
    private ProfileService profileService;

    @MockitoBean
    private JwtUtil jwtUtil;

    @MockitoBean
    private AppUserDetailsService appUserDetailsService;

    @Test
    @WithMockUser
    void emailIncomeExcel_ShouldReturnOk() throws Exception {
        doNothing().when(excelService).writeIncomesToExcel(any(ByteArrayOutputStream.class), anyList());
        doNothing().when(emailService).sendEmailWithAttachment(anyString(), anyString(), anyString(), any(byte[].class), anyString());

        mockMvc.perform(get("/email/income-excel")).andExpect(status().isOk());
    }

    @Test
    @WithMockUser
    void emailExpenseExcel_ShouldReturnOk() throws Exception {
        doNothing().when(excelService).writeExpensesToExcel(any(ByteArrayOutputStream.class), anyList());
        doNothing().when(emailService).sendEmailWithAttachment(anyString(), anyString(), anyString(), any(byte[].class), anyString());

        mockMvc.perform(get("/email/expense-excel")).andExpect(status().isOk());
    }

    @Test
    void emailIncomeExcel_ShouldBeUnauthorized_WhenNoAuthentication() throws Exception {
        mockMvc.perform(get("/email/income-excel")).andExpect(status().isUnauthorized());
    }

    @Test
    void emailExpenseExcel_ShouldBeUnauthorized_WhenNoAuthentication() throws Exception {
        mockMvc.perform(get("/email/expense-excel")).andExpect(status().isUnauthorized());
    }
}
