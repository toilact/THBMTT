# TH_BMTT - Thực hành Bảo mật thông tin

Project Maven, cần JDK 22 trở lên.

Mở bằng NetBeans: File > Open Project > chọn thư mục `TH_BMTT`.
Lần đầu mở cần có mạng để Maven tải thư viện BouncyCastle.
Chạy từng bài: chuột phải vào file form > Run File (Shift + F6).

| Tuần | Bài | File chạy |
|------|-----|-----------|
| week_01 | Caesar | `frm_Caesar` |
| week_01 | Vigenère | `frm_Vigenere` |
| week_02 | Rail Fence | `frm_RailFence` |
| week_02 | Playfair | `frm_Playfair` |
| week_02 | Transposition | `frm_Transposition` |
| week_02 | Autokey | `frm_Autokey` |
| week_03 | DES | `frm_DES` |
| week_03 | Triple DES | `frm_TripleDES` |
| week_03 | AES | `frm_AES` |
| week_03 | RC4 | `frm_RC4` |
| week_03 | Twofish | `frm_Twofish` |
| week_04 | RSA (console) | `RSADemo` |
| week_04 | RSA | `frm_RSA` |
| week_04 | ECC | `frm_ECC` |
| week_04 | RSA kết hợp AES | `frm_RSA_AES` |
| week_05 | MD5 | `frm_MD5` |
| week_05 | SHA-1, SHA-256, SHA-512 | `frmSHA` |
| week_05 | Băm file SHA-256 | `frmFileHash` |
| week_05 | Tạo chứng chỉ SSL | `frmSSL` |

Độ dài khoá (ký tự không dấu):

- DES: ít nhất 8, chỉ dùng 8 ký tự đầu
- Triple DES: đúng 24
- AES: mật khẩu đăng nhập dài 16, 24 hoặc 32
- Twofish: key 16, 24 hoặc 32, IV đúng 16
