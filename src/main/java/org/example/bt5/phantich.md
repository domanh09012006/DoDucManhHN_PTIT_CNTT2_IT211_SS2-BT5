Phần 1 - Phân tích logic
Thiết kế API cho 3 điều ước

-Có thể thiết kế:

    POST /api/genie/wish/item → tạo item mới
    PUT /api/genie/wish/status/{id} → đổi trạng thái item
    GET /api/genie/wish/random → nhận thông tin ngẫu nhiên

-Mỗi API tương ứng với một “điều ước”.

Ví dụ:
    
    {
        "message": "Thần đèn đã hết lượt ước!"
    }

Dữ liệu không hợp lệ
400 Bad Request
    Ví dụ:

    {
        "message": "Tên item không được để trống!"
    }

Lưu lịch sử điều ước

Có thể dùng:

List<String> history

để lưu:

điều ước thành công
điều ước bị từ chối

Sau đó tạo API: "GET /api/genie/history" để xem lịch sử.



