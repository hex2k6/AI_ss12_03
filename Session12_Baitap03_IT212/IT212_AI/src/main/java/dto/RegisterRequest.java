package dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

/**
 * Đối tượng nhận dữ liệu yêu cầu đăng ký mở tài khoản ngân hàng trực tuyến.
 *
 * @author Senior Backend Developer
 * @since 1.0.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {

    /**
     * Họ và tên đầy đủ của khách hàng (Không được phép bỏ trống).
     */
    @NotBlank(message = "Họ và tên không được để trống")
    private String fullName;

    /**
     * Số điện thoại đăng ký (Không được phép bỏ trống).
     */
    @NotBlank(message = "Số điện thoại không được để trống")
    private String phone;

    /**
     * Địa chỉ Email liên hệ (Phải đúng định dạng chuẩn RFC 5322).
     */
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    /**
     * Số căn cước công dân (Phải đúng định dạng 12 chữ số).
     */
    @NotBlank(message = "Số CCCD không được để trống")
    @Pattern(regexp = "^\\d{12}$", message = "Số CCCD phải chứa đúng 12 chữ số")
    private String citizenId;
}
