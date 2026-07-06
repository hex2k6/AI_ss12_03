package entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Thực thể lưu trữ thông tin thực thể tài khoản mở trực tuyến (eKYC).
 *
 * @author Senior Backend Developer
 * @since 1.0.0
 */
@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    /**
     * Định danh tài khoản duy nhất (UUID dạng String).
     */
    @Id
    @Column(name = "account_id", length = 36, nullable = false)
    private String accountId;

    /**
     * Họ và tên đầy đủ của chủ tài khoản.
     */
    @Column(name = "full_name", nullable = false)
    private String fullName;

    /**
     * Số điện thoại liên lạc liên kết với tài khoản.
     */
    @Column(name = "phone", unique = true, nullable = false, length = 15)
    private String phone;

    /**
     * Email liên lạc liên kết với tài khoản.
     */
    @Column(name = "email", unique = true, nullable = false, length = 50)
    private String email;

    /**
     * Số thẻ căn cước công dân (CCCD) gồm 12 chữ số.
     */
    @Column(name = "citizen_id", unique = true, nullable = false, length = 12)
    private String citizenId;

    /**
     * Số tài khoản ngân hàng ngẫu nhiên gồm 10 chữ số.
     */
    @Column(name = "account_number", unique = true, nullable = false, length = 10)
    private String accountNumber;

    /**
     * Trạng thái phê duyệt/hoạt động của tài khoản (PENDING hoặc ACTIVE).
     */
    @Column(name = "status", nullable = false, length = 10)
    private String status;
}
