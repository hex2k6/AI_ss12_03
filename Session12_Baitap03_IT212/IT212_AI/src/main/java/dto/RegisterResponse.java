package dto;

import lombok.*;

/**
 * Đối tượng phản hồi sau khi hoàn tất đăng ký mở tài khoản.
 *
 * @author Senior Backend Developer
 * @since 1.0.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterResponse {

    /**
     * Mã định danh tài khoản vừa sinh mới.
     */
    private String accountId;

    /**
     * Số tài khoản ngân hàng ngẫu nhiên gồm 10 chữ số.
     */
    private String accountNumber;

    /**
     * Trạng thái phê duyệt ban đầu (Mặc định: PENDING).
     */
    private String status;
}
