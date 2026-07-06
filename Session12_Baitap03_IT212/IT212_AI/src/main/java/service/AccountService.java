package service;

import dto.RegisterRequest;
import dto.RegisterResponse;

/**
 * Giao diện khai báo dịch vụ quản lý các nghiệp vụ liên quan đến tài khoản ngân hàng.
 *
 * @author Senior Backend Developer
 * @since 1.0.0
 */
public interface AccountService {

    /**
     * Thực hiện nghiệp vụ đăng ký mở tài khoản ngân hàng trực tuyến (eKYC) cơ bản.
     *
     * @param request dữ liệu yêu cầu đăng ký hợp lệ từ người dùng
     * @return kết quả phản hồi chứa mã tài khoản, số tài khoản và trạng thái sau đăng ký
     */
    RegisterResponse registerAccount(RegisterRequest request);
}
