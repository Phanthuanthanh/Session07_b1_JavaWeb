1. Tại sao Tên cửa hàng bị null?
Sai lệch định danh: Trong Spring MVC, Data Binding hoạt động dựa trên việc khớp thuộc tính name của thẻ <input> với tên trường (field) trong class Java.
Thực tế: Thuộc tính trong class là name, nhưng thẻ HTML lại đặt name="restaurantName".
Kết quả: Spring không tìm thấy trường nào tên là restaurantName trong đối tượng RestaurantProfile để đổ dữ liệu vào, dẫn đến giá trị name mặc định là null.

2. Tại sao Checkbox active không hoạt động đúng?
Sai kiểu dữ liệu (Data Type Mismatch): Thẻ HTML đang để value="MỞ_CỬA" (kiểu String), trong khi trường dữ liệu trong Java là active (kiểu boolean). Spring không thể tự chuyển đổi chuỗi chữ Tiếng Việt sang giá trị true/false.
Thiếu giá trị mặc định: Với HTML thuần, nếu checkbox không được tích, trình duyệt sẽ không gửi bất kỳ dữ liệu nào về Server. Điều này khiến Backend không thể nhận biết được trạng thái "Đóng cửa" (false) một cách chính xác nếu không có cơ chế xử lý trường ẩn (hidden field) hoặc mặc định.