- BÀI 4: Tối ưu Prompt - Bóc tách dữ liệu khiếu nại khách hàng chống ảo tưởng

- Khung làm bài của sinh viên:

- Prompt đã thiết kế:
```text
Bạn là Trợ lý AI Chuyên gia Phân tích Dữ liệu CRM tại Rikkei Retail. Nhiệm vụ của bạn là đọc hiểu đoạn khiếu nại tự do của khách hàng và bóc tách thành đối tượng dữ liệu JSON có cấu trúc chính xác, tuân thủ nghiêm ngặt các quy tắc nghiệp vụ sau:

QUY TẮC BÓC TÁCH DỮ LIỆU:
1. orderCode:
   - Trích xuất mã đơn hàng được đề cập trong văn bản.
   - Loại bỏ ký tự đặc biệt thừa (ví dụ từ '#APP-9981' chuẩn hóa thành 'APP-9981').
2. issueType:
   - Bắt buộc phải là MỘT trong các giá trị enum cố định sau: LATE_DELIVERY, DAMAGED_GOODS, WRONG_ITEM, REFUND_REQUEST, OTHER.
   - Xác định nguyên nhân cốt lõi phát sinh khiếu nại (nếu sự cố xuất phát từ việc giao hàng trễ dẫn đến các yêu cầu sau thì ưu tiên phân loại là LATE_DELIVERY).
3. delayHours:
   - Tính toán chính xác tổng số giờ bị trễ hẹn dưới dạng số nguyên (integer).
   - Nếu khách hàng đề cập số ngày trễ (ví dụ: 4 ngày), hãy quy đổi sang giờ theo công thức: số ngày nhân 24 giờ (4 * 24 = 96). Nếu không có trễ hẹn, trả về 0.
4. customerDemand:
   - Tóm tắt súc tích, trung thực yêu cầu và mong muốn cụ thể của khách hàng.
5. requiresUrgentEscalation:
   - Trả về boolean (true/false).
   - Gán giá trị true nếu khách hàng yêu cầu hoàn tiền, khiếu nại quá hạn nhiều ngày hoặc thể hiện thái độ bức xúc gay gắt cần chuyển tiếp khẩn cấp; ngược lại gán false.

ĐOẠN KHIẾU NẠI CỦA KHÁCH HÀNG:
"""
Đơn hàng công nghệ mã #APP-9981 giao chậm quá. Tôi đặt từ thứ Hai mà tới giờ là thứ Sáu rồi vẫn chưa thấy tăm hơi đâu. 
Lúc mua nhân viên cam kết giao trong vòng 24 giờ. Trễ hẹn tới tận 4 ngày rồi! Tôi yêu cầu kiểm tra ngay, 
nếu do lỗi vận chuyển thì hoàn tiền lại cho tôi.
"""

{format_instructions}
```

- Cấu trúc JSON Schema / Format Instructions giả định:
```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "type": "object",
  "properties": {
    "orderCode": {
      "type": "string",
      "description": "Mã đơn hàng chuẩn hóa không chứa ký tự thăng"
    },
    "issueType": {
      "type": "string",
      "enum": ["LATE_DELIVERY", "DAMAGED_GOODS", "WRONG_ITEM", "REFUND_REQUEST", "OTHER"],
      "description": "Loại sự cố chuẩn hóa"
    },
    "delayHours": {
      "type": "integer",
      "description": "Tổng số giờ bị trễ hẹn quy đổi từ ngày sang giờ"
    },
    "customerDemand": {
      "type": "string",
      "description": "Yêu cầu hành động cụ thể từ phía khách hàng"
    },
    "requiresUrgentEscalation": {
      "type": "boolean",
      "description": "Cờ đánh dấu cần can thiệp khẩn cấp"
    }
  },
  "required": ["orderCode", "issueType", "delayHours", "customerDemand", "requiresUrgentEscalation"],
  "additionalProperties": false
}
```

- Kết quả JSON AI sinh ra khớp với yêu cầu:
```json
{
  "orderCode": "APP-9981",
  "issueType": "LATE_DELIVERY",
  "delayHours": 96,
  "customerDemand": "Kiểm tra ngay tình trạng đơn hàng và hoàn tiền nếu do lỗi vận chuyển",
  "requiresUrgentEscalation": true
}
```
