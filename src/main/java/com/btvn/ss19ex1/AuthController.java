package com.btvn.ss19ex1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private TokenService tokenService;

    /**
     * API Tạo Token khi truyền vào username qua Query Parameter
     * URL test: GET http://localhost:8080/api/v1/auth/token?username=tranghtm
     */
    @GetMapping("/token")
    public ResponseEntity<Map<String, Object>> createToken(@RequestParam String username) {
        String token = tokenService.generateAccessToken(username);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Tạo Access Token thành công!");
        response.put("username", username);
        response.put("accessToken", token);
        response.put("note", "Token này có thời hạn hiệu lực đúng 15 phút.");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /**
     * API Kiểm tra xem token gửi lên còn hạn và hợp lệ không
     * URL test: POST http://localhost:8080/api/v1/auth/validate
     */
    @PostMapping("/validate")
    public ResponseEntity<Map<String, Object>> checkToken(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        boolean isValid = tokenService.validateToken(token);

        Map<String, Object> response = new HashMap<>();
        if (isValid) {
            response.put("status", "VALID");
            response.put("message", "Token hợp lệ và còn thời hạn sử dụng.");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.put("status", "INVALID");
            response.put("message", "Token đã hết hạn hoặc không hợp lệ!");
            return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
        }
    }
}