package org.example.bai3.tool;

import org.example.bai3.model.TransferRequest;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class BankTransferTool {

    @Tool(description = "Thực hiện chuyển tiền ngân hàng giữa các tài khoản")
    public String bankTransfer(TransferRequest request) {
        System.out.println("Thực hiện chuyển tiền với thông tin: " + request);
        return "Chuyển tiền thành công!";
    }
}
