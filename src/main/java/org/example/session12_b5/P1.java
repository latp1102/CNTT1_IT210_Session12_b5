package org.example.session12_b5;

public class P1 {
    // các lỗi
    // th1: ảnh avatar ko hiển thị do đặt sai vị trí
    // src/main/resources/images(sai) -> src/main/resources/static/images(đúng)
    // th2: xung đột cổng 8080
    // mặc định ban đầu là 8080, nếu tomcat khác spring khác đang chạy -> lỗi thay bằng cổng 8081
    // th3: ko thêm dependency web
    // thiếu spring-boot-starter-web
}
