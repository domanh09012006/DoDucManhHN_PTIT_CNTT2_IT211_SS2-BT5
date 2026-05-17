package org.example.bt5.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/genie")
public class GenieController {
    private static int wishesLeft = 3;
    private static List<String> history = new ArrayList<>();
    private static List<Map<String, Object>> items = new ArrayList<>();

    private boolean hasWishesLeft() {
        return wishesLeft > 0;
    }

    private void useWish() {
        wishesLeft--;
    }

    @PostMapping("/wish/item")
    public ResponseEntity<?> createItem(@RequestBody Map<String, String> request) {

        if (!hasWishesLeft()) {

            history.add("Từ chối tạo item vì hết lượt ước");

            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of(
                            "message",
                            "Thần đèn đã hết lượt ước!"
                    ));
        }

        String name = request.get("name");

        if (name == null || name.trim().isEmpty()) {

            history.add("Tạo item thất bại do thiếu tên");

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "message",
                            "Tên item không được để trống!"
                    ));
        }

        Map<String, Object> item = new HashMap<>();

        item.put("id", items.size() + 1);
        item.put("name", name);
        item.put("status", "NEW");

        items.add(item);

        useWish();

        history.add("Đã tạo item: " + name);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(item);
    }

    // Điều ước 2: đổi trạng thái item
    @PutMapping("/wish/status/{id}")
    public ResponseEntity<?> updateStatus(
            @PathVariable int id,
            @RequestBody Map<String, String> request) {

        if (!hasWishesLeft()) {

            history.add("Từ chối cập nhật trạng thái vì hết lượt ước");

            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of(
                            "message",
                            "Thần đèn đã hết lượt ước!"
                    ));
        }

        String status = request.get("status");

        if (status == null || status.trim().isEmpty()) {

            history.add("Cập nhật trạng thái thất bại");

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "message",
                            "Status không được để trống!"
                    ));
        }

        for (Map<String, Object> item : items) {

            if ((int) item.get("id") == id) {

                item.put("status", status);

                useWish();

                history.add("Đã cập nhật trạng thái item ID " + id);

                return ResponseEntity.ok(item);
            }
        }

        history.add("Không tìm thấy item ID " + id);

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message",
                        "Không tìm thấy item!"
                ));
    }

    // Điều ước 3: lấy thông tin ngẫu nhiên
    @GetMapping("/wish/random")
    public ResponseEntity<?> randomWish() {

        if (!hasWishesLeft()) {

            history.add("Từ chối random wish vì hết lượt ước");

            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of(
                            "message",
                            "Thần đèn đã hết lượt ước!"
                    ));
        }

        useWish();

        history.add("Đã nhận thông tin ngẫu nhiên");

        return ResponseEntity.ok(Map.of(
                "message",
                "Hôm nay là một ngày may mắn!"
        ));
    }

    // Xem lịch sử điều ước
    @GetMapping("/history")
    public ResponseEntity<List<String>> getHistory() {

        return ResponseEntity.ok(history);
    }
}