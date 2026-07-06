package repository;

import entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interface Repository quản lý các tương tác CSDL với thực thể {@link Account}.
 *
 * @author Senior Backend Developer
 * @since 1.0.0
 */
@Repository
public interface AccountRepository extends JpaRepository<Account, String> {

    /**
     * Kiểm tra sự tồn tại của số điện thoại đã đăng ký.
     *
     * @param phone số điện thoại cần kiểm tra
     * @return true nếu đã tồn tại, ngược lại false
     */
    boolean existsByPhone(String phone);

    /**
     * Kiểm tra sự tồn tại của email đã đăng ký.
     *
     * @param email địa chỉ email cần kiểm tra
     * @return true nếu đã tồn tại, ngược lại false
     */
    boolean existsByEmail(String email);

    /**
     * Kiểm tra sự tồn tại của căn cước công dân đã đăng ký.
     *
     * @param citizenId số CCCD cần kiểm tra
     * @return true nếu đã tồn tại, ngược lại false
     */
    boolean existsByCitizenId(String citizenId);

    /**
     * Kiểm tra sự tồn tại của số tài khoản trong hệ thống để tránh trùng lặp khi sinh ngẫu nhiên.
     *
     * @param accountNumber số tài khoản cần kiểm tra
     * @return true nếu đã tồn tại, ngược lại false
     */
    boolean existsByAccountNumber(String accountNumber);
}
