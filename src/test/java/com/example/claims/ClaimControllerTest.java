package com.example.claims;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ClaimControllerTest {

 @Autowired
 private MockMvc mockMvc;

 @Test
 void contextLoads() {
 }

 @Test
 void testSubmitClaim() throws Exception {
  String json = "{\"customerId\":\"CUST300\",\"description\":\"Test claim\",\"amount\":1000.0}";
  mockMvc.perform(post("/claims")
    .contentType(MediaType.APPLICATION_JSON)
    .content(json))
    .andExpect(status().isOk())
    .andExpect(jsonPath("$.customerId").value("CUST300"))
    .andExpect(jsonPath("$.description").value("Test claim"))
    .andExpect(jsonPath("$.amount").value(1000.0))
    .andExpect(jsonPath("$.status").value("SUBMITTED"));
 }

 @Test
 void testGetClaimsByCustomer() throws Exception {
  mockMvc.perform(get("/claims/customer/CUST100"))
    .andExpect(status().isOk())
    .andExpect(jsonPath("$[0].customerId").value("CUST100"))
    .andExpect(jsonPath("$[1].customerId").value("CUST100"));
 }

 @Test
 void testUpdateStatus() throws Exception {
  String json = "{\"status\":\"APPROVED\"}";
  mockMvc.perform(put("/claims/1/status")
    .contentType(MediaType.APPLICATION_JSON)
    .content(json))
    .andExpect(status().isOk())
    .andExpect(jsonPath("$.id").value(1))
    .andExpect(jsonPath("$.status").value("APPROVED"));
 }

 @Test
 void testGetDuplicates() throws Exception {
  mockMvc.perform(get("/claims/duplicates"))
    .andExpect(status().isOk())
    .andExpect(jsonPath("$[0].customerId").value("CUST100"))
    .andExpect(jsonPath("$[0].description").value("Car accident"));
 }
}
