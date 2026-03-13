CREATE DATABASE TroChoiDonGian;
GO

USE TroChoiDonGian;

CREATE TABLE KetQua (
    ma INT PRIMARY KEY IDENTITY(1,1),
    diem INT NOT NULL,
    thoi_gian_choi INT NOT NULL,
    thoi_diem_choi DATETIME DEFAULT GETDATE()
);