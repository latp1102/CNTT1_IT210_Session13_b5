package org.example.session13_b5;

public class P1 {
    // @OneToMany(mappedBy = "prescription",
    //           fetch = FetchType.LAZY)
    //private List<PrescriptionDetail> details;
    // Luồng lỗi
    //Controller gọi Service lấy danh sách đơn thuốc
    //Hibernate mở Session
    //Query Prescription
    //Session đóng
    //Thymeleaf truy cập:${prescription.details}
    // khắc phục
    //Initialize thủ công
    //Hibernate.initialize(p.getDetails());
}
