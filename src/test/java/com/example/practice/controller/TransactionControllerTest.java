package com.example.practice.controller;

// TODO: Add the following imports:
//   - com.example.practice.dto.CreateTransactionRequest
//   - com.example.practice.dto.TransactionResponse
//   - com.example.practice.dto.UpdateStatusRequest
//   - com.example.practice.entity.TransactionStatus
//   - com.example.practice.service.TransactionService
//   - com.fasterxml.jackson.databind.ObjectMapper
//   - org.junit.jupiter.api.Test
//   - org.springframework.beans.factory.annotation.Autowired
//   - org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
//   - org.springframework.boot.test.mock.mockito.MockBean
//   - org.springframework.http.MediaType
//   - org.springframework.test.web.servlet.MockMvc
//   - java.math.BigDecimal
//   - static org.mockito.Mockito.*
//   - static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*
//   - static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*

// TODO: Add @WebMvcTest(TransactionController.class) annotation
// TODO: Add @ExtendWith(MockitoExtension.class) if needed
public class TransactionControllerTest {

    // TODO: @Autowired MockMvc mockMvc;
    // TODO: @MockBean TransactionService transactionService;
    // TODO: @Autowired ObjectMapper objectMapper;

    @org.junit.jupiter.api.Disabled("Implement this after completing the controller")
    @org.junit.jupiter.api.Test
    void createTransaction_shouldReturn201_whenRequestIsValid() throws Exception {
        // ARRANGE
        // TODO: Build a CreateTransactionRequest with valid fields
        // TODO: Build a TransactionResponse that the mock service will return
        // TODO: Stub: when(transactionService.createTransaction(any())).thenReturn(mockResponse)

        // ACT + ASSERT
        // TODO: Perform POST /api/transactions with JSON body
        // TODO: Assert status is 201
        // TODO: Assert response body contains referenceNumber field
    }

    @org.junit.jupiter.api.Disabled("Implement this after completing the controller")
    @org.junit.jupiter.api.Test
    void createTransaction_shouldReturn400_whenReferenceNumberIsBlank() throws Exception {
        // ARRANGE
        // TODO: Build a CreateTransactionRequest with a blank referenceNumber

        // ACT + ASSERT
        // TODO: Perform POST /api/transactions with the invalid body
        // TODO: Assert status is 400
    }

    @org.junit.jupiter.api.Disabled("Implement this after completing the controller")
    @org.junit.jupiter.api.Test
    void getTransactionById_shouldReturn200_whenTransactionExists() throws Exception {
        // ARRANGE
        // TODO: Build a TransactionResponse
        // TODO: Stub: when(transactionService.getTransactionById(1L)).thenReturn(mockResponse)

        // ACT + ASSERT
        // TODO: Perform GET /api/transactions/1
        // TODO: Assert status is 200
        // TODO: Assert response body contains id field
    }

    @org.junit.jupiter.api.Disabled("Implement this after completing the controller")
    @org.junit.jupiter.api.Test
    void getTransactionById_shouldReturn404_whenTransactionNotFound() throws Exception {
        // ARRANGE
        // TODO: Stub: when(transactionService.getTransactionById(99L))
        //             .thenThrow(new ResourceNotFoundException("not found"))

        // ACT + ASSERT
        // TODO: Perform GET /api/transactions/99
        // TODO: Assert status is 404
    }

    @org.junit.jupiter.api.Disabled("Implement this after completing the controller")
    @org.junit.jupiter.api.Test
    void updateStatus_shouldReturn200_withUpdatedStatus() throws Exception {
        // ARRANGE
        // TODO: Build an UpdateStatusRequest with status COMPLETED
        // TODO: Build a TransactionResponse with status COMPLETED
        // TODO: Stub: when(transactionService.updateStatus(eq(1L), any())).thenReturn(mockResponse)

        // ACT + ASSERT
        // TODO: Perform PUT /api/transactions/1/status with JSON body
        // TODO: Assert status is 200
        // TODO: Assert response body has status COMPLETED
    }

    @org.junit.jupiter.api.Disabled("Implement this after completing the controller")
    @org.junit.jupiter.api.Test
    void deleteTransaction_shouldReturn204() throws Exception {
        // ARRANGE
        // TODO: Stub: doNothing().when(transactionService).deleteById(1L)

        // ACT + ASSERT
        // TODO: Perform DELETE /api/transactions/1
        // TODO: Assert status is 204
    }

    @org.junit.jupiter.api.Disabled("Implement this after completing the controller")
    @org.junit.jupiter.api.Test
    void getSummary_shouldReturn200_withSummaryResponse() throws Exception {
        // ARRANGE
        // TODO: Build a TransactionSummaryResponse
        // TODO: Stub: when(transactionService.getSummary()).thenReturn(mockSummary)

        // ACT + ASSERT
        // TODO: Perform GET /api/transactions/summary
        // TODO: Assert status is 200
        // TODO: Assert response body contains totalCount
    }
}
