CREATE DATABASE QUANLYDANHMUC

CREATE TABLE `danh_muc` (
	`ghi_chu` VARCHAR(255) NULL DEFAULT NULL COLLATE 'utf8mb4_unicode_ci',
	`ma_danh_muc` VARCHAR(255) NOT NULL COLLATE 'utf8mb4_unicode_ci',
	`nguoi_quan_ly` VARCHAR(255) NULL DEFAULT NULL COLLATE 'utf8mb4_unicode_ci',
	`ten_danh_muc` VARCHAR(255) NULL DEFAULT NULL COLLATE 'utf8mb4_unicode_ci',
	PRIMARY KEY (`ma_danh_muc`) USING BTREE
)
COLLATE='utf8mb4_unicode_ci'
ENGINE=InnoDB
;

CREATE TABLE `tin_tuc` (
	`lien_ket` VARCHAR(255) NOT NULL COLLATE 'utf8mb4_unicode_ci',
	`ma_danh_muc` VARCHAR(255) NOT NULL COLLATE 'utf8mb4_unicode_ci',
	`ma_tin_tuc` VARCHAR(255) NOT NULL COLLATE 'utf8mb4_unicode_ci',
	`noi_dung_tt` VARCHAR(255) NOT NULL COLLATE 'utf8mb4_unicode_ci',
	`tieu_de` VARCHAR(255) NOT NULL COLLATE 'utf8mb4_unicode_ci',
	PRIMARY KEY (`ma_tin_tuc`) USING BTREE,
	INDEX `FKmphm1ugn89eylex62g9lpjf7d` (`ma_danh_muc`) USING BTREE,
	CONSTRAINT `FKmphm1ugn89eylex62g9lpjf7d` FOREIGN KEY (`ma_danh_muc`) REFERENCES `danh_muc` (`ma_danh_muc`) ON UPDATE RESTRICT ON DELETE RESTRICT
)
COLLATE='utf8mb4_unicode_ci'
ENGINE=InnoDB
;

INSERT INTO danh_muc (ma_danh_muc, ten_danh_muc, nguoi_quan_ly, ghi_chu) 
VALUES 
    ('CN', 'Công Nghệ', 'Nguyễn Văn A', 'Danh mục về công nghệ mới.'),
    ('TT', 'Thời Trang', 'Trần Thị B', 'Danh mục về xu hướng thời trang.'),
    ('DL', 'Du Lịch', 'Lê Văn C', 'Danh mục về các địa điểm du lịch hấp dẫn.'),
    ('TTX', 'Thể Thao', 'Phạm Thị D', 'Danh mục về các môn thể thao phổ biến.');
    
INSERT INTO tin_tuc (ma_tin_tuc, tieu_de, noi_dung_tt, lien_ket, ma_danh_muc) 
VALUES 
    ('TT001', 'Cập nhật mới nhất về công nghệ', 'Trong những năm gần đây, công nghệ đã có những bước tiến vượt bậc, từ trí tuệ nhân tạo đến điện toán đám mây.', 'http://example.com/cong-nghe', 'CN'),

    ('TT002', 'Tình hình thời tiết mùa đông', 'Dự báo thời tiết cho mùa đông năm nay sẽ lạnh hơn so với năm trước.', 'http://example.com/thoi-tiet-mua-dong', 'TT'),

    ('TT003', 'Sự kiện thể thao lớn nhất năm', 'Các vận động viên hàng đầu sẽ tranh tài tại sự kiện thể thao lớn nhất năm vào tháng tới.', 'http://example.com/su-kien-the-thao', 'TT'),

    ('TT004', 'Những xu hướng du lịch 2024', 'Năm 2024 sẽ chứng kiến sự phát triển mạnh mẽ của các hình thức du lịch mới.', 'http://example.com/xu-huong-du-lich', 'DL');