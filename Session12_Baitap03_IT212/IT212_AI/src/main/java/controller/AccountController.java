package controller;

import dto.RegisterRequest;
import dto.RegisterResponse;
import service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller chịu trách nhiệm tiếp nhận và điều hướng luồng thông tin yêu cầu giao dịch tài khoản.
 * Cung cấp cổng REST API dành cho các ứng dụng Client hoặc hệ thống Frontend.
 *
 * @author Senior Backend Developer
 * @since 1.0.0
 */
@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    /**
     * Khởi tạo AccountController qua Constructor Injection.
     *
     * @param accountService Dịch vụ xử lý nghiệp vụ tài khoản
     */
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    /**
     * REST API đăng ký mở tài khoản ngân hàng eKYC mới.
     * Xử lý HTTP POST yêu cầu tại đường dẫn '/api/accounts/register'.
     *
     * @param request Chứa cấu trúc thông tin khách hàng đăng ký đã được validate bằng Jakarta Bean Validation
     * @return ResponseEntity chứa thông tin kết quả phản hồi đăng ký và trạng thái HTTP CREATED (201)
     */
    @PostMapping("/register")
    public ResponseEntity<?> registerAccount(@Valid @RequestBody RegisterRequest request) {
        // Thực hiện xử lý nghiệp vụ đăng ký
        try {
            // Thực hiện tiếp nhận và xử lý đăng ký tài khoản từ phía nghiệp vụ
            RegisterResponse response = accountService.registerAccount(request);
            
            // Trả đối tượng phản hồi cùng HTTP Status 201 Created khi đăng ký thành công
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            // Xử lý các lỗi liên quan đến nghiệp vụ bị vi phạm (như trùng dữ liệu duy nhất đã có sẵn)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            // Xử lý lỗi ngoại lệ không mong muốn phát sinh từ hệ thống
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Hệ thống đang gặp sự cố. Vui lòng thử lại sau!");
        }
    }
}
