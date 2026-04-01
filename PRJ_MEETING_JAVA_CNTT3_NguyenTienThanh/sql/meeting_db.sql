drop database if exists meeting_db;
create database meeting_db;
use meeting_db;

-- 1. bảng người dùng 
create table users (
    user_id int auto_increment primary key,
    username varchar(50) unique not null,
    password_hash varchar(255) not null,
    role enum('admin', 'employee', 'support', 'customer') not null,
    full_name varchar(100) not null,
    email varchar(100) unique,
    phone varchar(20),
    department varchar(100)
);

-- 2. bảng phòng họp
create table rooms (
    room_id int auto_increment primary key,
    room_name varchar(100) not null unique,
    room_type enum('standard', 'vip') default 'standard',
    price_per_hour decimal(18,2) not null check (price_per_hour >= 0),
    capacity int not null check (capacity > 0),
    location varchar(255) not null,
    description text 
);

-- 3. bảng thiết bị di động
create table equipments (
    equipment_id int auto_increment primary key,
    equipment_name varchar(100) not null unique,
    total_qty int not null check (total_qty >= 0),
    available_qty int not null check (available_qty >= 0)
);

-- 4. bảng dịch vụ đi kèm
create table services (
    service_id int auto_increment primary key,
    service_name varchar(100) not null unique,
    unit_price decimal(18,2) not null check (unit_price >= 0),
    unit varchar(50) not null 
);

-- 5. bảng đặt phòng lõi
create table bookings (
    booking_id int auto_increment primary key,
    employee_id int not null,
    room_id int not null,
    support_staff_id int, 
    start_time datetime not null,
    end_time datetime not null,
    participant_count int not null check (participant_count > 0),
    booking_status enum('pending', 'approved', 'rejected', 'cancelled') default 'pending',
    prep_status enum('pending', 'preparing', 'ready', 'missing_eq') default 'pending',
    foreign key (employee_id) references users(user_id),
    foreign key (room_id) references rooms(room_id),
    foreign key (support_staff_id) references users(user_id)
);

-- 6. bảng chi tiết thiết bị mượn thêm
create table booking_equipments (
    booking_id int not null,
    equipment_id int not null,
    quantity int not null check (quantity > 0),
    primary key (booking_id, equipment_id),
    foreign key (booking_id) references bookings(booking_id) on delete cascade,
    foreign key (equipment_id) references equipments(equipment_id)
);

-- 7. bảng chi tiết dịch vụ đi kèm
create table booking_services (
    booking_id int not null,
    service_id int not null,
    quantity int not null check (quantity > 0),
    primary key (booking_id, service_id),
    foreign key (booking_id) references bookings(booking_id) on delete cascade,
    foreign key (service_id) references services(service_id)
);

-- 8. bảng đánh giá
create table feedbacks (
    feedback_id int auto_increment primary key,
    booking_id int not null,
    user_id int not null, 
    rating int not null check (rating >= 1 and rating <= 5), 
    comment text, 
    created_at timestamp default current_timestamp,
    foreign key (booking_id) references bookings(booking_id) on delete cascade,
    foreign key (user_id) references users(user_id) on delete cascade
);

-- ==========================================
-- 1. BƠM DỮ LIỆU MẪU CHO BẢNG PHÒNG HỌP (rooms)
-- ==========================================
INSERT INTO rooms (room_name, room_type, price_per_hour, capacity, location, description) VALUES
('Phòng Họp Alpha', 'standard', 100000, 10, 'Tầng 1 - Tòa A', 'Phòng họp tiêu chuẩn, có bảng trắng, phù hợp họp nhóm nhỏ.'),
('Phòng Hội Đồng', 'vip', 500000, 20, 'Tầng 3 - Tòa A', 'Nội thất cao cấp, ghế da, màn hình tương tác thông minh 75 inch.'),
('Phòng Sáng Tạo', 'standard', 150000, 15, 'Tầng 2 - Tòa B', 'Không gian mở, tường kính bao quanh, view nhìn ra công viên.'),
('Hội Trường Lớn', 'vip', 1500000, 150, 'Tầng 1 - Tòa C', 'Có bục phát biểu, hệ thống âm thanh ánh sáng chuyên nghiệp.'),
('Phòng Phỏng Vấn 01', 'standard', 50000, 4, 'Tầng 2 - Tòa A', 'Phòng nhỏ, cách âm tuyệt đối, thiết kế ấm cúng.');


-- ==========================================
-- 2. BƠM DỮ LIỆU MẪU CHO BẢNG THIẾT BỊ (equipments)
-- Lưu ý: Mới thêm vào nên Số lượng sẵn có (available) = Tổng số lượng (total)
-- ==========================================
INSERT INTO equipments (equipment_name, total_qty, available_qty) VALUES
('Máy chiếu Panasonic X200', 5, 5),
('Micro không dây Sony', 15, 15),
('Bảng từ trắng di động', 4, 4),
('Bút chỉ Laser Logitech', 10, 10),
('Cáp chuyển đổi HDMI-TypeC', 20, 20);


-- ==========================================
-- 3. (TẶNG KÈM) BƠM DỮ LIỆU MẪU CHO BẢNG DỊCH VỤ (services)
-- ==========================================
INSERT INTO services (service_name, unit_price, unit) VALUES
('Tiệc Teabreak (Bánh ngọt + Trà)', 50000, 'Suất'),
('Nước suối Aquafina 500ml', 10000, 'Chai'),
('Cà phê pha phin', 25000, 'Ly'),
('Lẵng hoa tươi để bàn', 300000, 'Lẵng'),
('In ấn tài liệu màu (A4)', 5000, 'Trang');