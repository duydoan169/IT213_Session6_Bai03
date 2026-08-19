package org.example.bai3.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record TransferRequest(
        @JsonProperty("fromAccount") @JsonPropertyDescription("The account number to transfer from") String fromAccount,
        @JsonProperty("toAccount") @JsonPropertyDescription("The account number to transfer to") String toAccount,
        @JsonProperty("amount") @JsonPropertyDescription("The amount to transfer") double amount,
        @JsonProperty("bank") @JsonPropertyDescription("The name of the bank for the destination account") String bank,
        @JsonProperty("description") @JsonPropertyDescription("The description for the transfer") String description
) {
}
