package service;

import dto.RegisterRequest;
import dto.RegisterResponse;
import entity.Account;
import repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;
import java.util.UUID;

/**
 * Lớp triển khai các nghiệp vụ liên quan đến tài khoản ngân hàng trực tuyến.
 *
 * @author Senior Backend Developer
 * @since 1.0.0
 */
@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final Random random = new Random();

    /**
     * Khởi tạo AccountServiceImpl thông qua cơ chế Constructor Injection.
     *
     * @param accountRepository Interface repository kết nối CSDL và xử lý dữ liệu Account
     */
    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    /**
     * {@inheritDoc}
     * Cài đặt quy trình đăng ký mở tài khoản chính xác và tuân thủ các quy tắc dữ liệu ngân hàng.
     */
    @Override
    @Transactional
    public RegisterResponse registerAccount(RegisterRequest request) {
        
        // == BƯỚC 1: KIỂM TRA TRÙNG LẶP DỮ LIỆU ĐĂNG KÍ (RÀNG BUỘC DUY NHẤT) ==
        
        // Kiểm tra trùng lặp Số điện thoại (Chỉ 1 số điện thoại duy nhất được mở tài khoản ngân hàng)
        if (accountRepository.existsByPhone(request.getPhone())) {
            throw new IllegalArgumentException("Số điện thoại này đã được đăng ký trong hệ thống!");
        }

        // Kiểm tra trùng lặp Email đăng ký trên hệ thống
        if (accountRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email này đã được sử dụng!");
        }

        // Kiểm tra trùng lặp Số CCCD (Bắt buộc duy nhất để tuân thủ quy trình phòng chống gian lận)
        if (accountRepository.existsByCitizenId(request.getCitizenId())) {
            throw new IllegalArgumentException("Khách hàng đã mở tài khoản bằng số căn cước công dân này!");
        }

        // == BƯỚC 2: SINH SỐ TÀI KHOẢN NGẪU NHIÊN 10 CHỮ SỐ KHÔNG TRÙNG LẶP ==
        String accountNumber;
        do {
            accountNumber = generateRandomAccountNumber();
        } while (accountRepository.existsByAccountNumber(accountNumber)); // Lặp lại nếu ngẫu nhiên sinh trùng số có sẵn trong DB

        // == BƯỚC 3: PHÁT SINH ID TÀI KHOẢN (UUID) VÀ THIẾT LẬP TRẠNG THÁI MẶC ĐỊNH ==
        String accountId = UUID.randomUUID().toString();

        // Khởi tạo một đối tượng Account lưu trữ thực tế
        Account newAccount = Account.builder()
                .accountId(accountId)
                .fullName(request.getFullName())
                .phone(request.getPhone())
                .email(request.getEmail())
                .citizenId(request.getCitizenId())
                .accountNumber(accountNumber)
                .status("PENDING") // Quy trình eKYC mặc định đăng ký lần đầu ở trạng thái Chờ phê duyệt (PENDING)
                .build();

        // == BƯỚC 4: LƯU THÔNG TIN TÀI KHOẢN VÀO CƠ SỞ DỮ LIỆU ==
        accountRepository.save(newAccount);

        // == BƯỚC 5: XÂY DỰNG PHẢN HỒI PHÙ HỢP GỬI LÊN CHO CLIENT ==
        return RegisterResponse.builder()
                .accountId(newAccount.getAccountId())
                .accountNumber(newAccount.getAccountNumber())
                .status(newAccount.getStatus())
                .build();
    }

    /**
     * Sinh số tài khoản ngân hàng gồm đúng 10 chữ số ngẫu nhiên.
     * Đầu số sinh đảm bảo nằm trong khoảng từ 1,000,000,000 tới 9,999,999,999.
     *
     * @return Chuỗi gồm 10 chữ số ngẫu nhiên
     */
    private String generateRandomAccountNumber() {
        // Sinh ngẫu nhiên số kiểu long có 10 chữ số
        long number = 1000000000L + (long) (random.nextDouble() * 9000000000L);
        return String.valueOf(number);
    }
}
