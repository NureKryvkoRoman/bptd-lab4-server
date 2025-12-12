package ua.nure.kryvko.dh;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/")
@RestController
public class ConnectionController {
    @RequestMapping("params")
    ResponseEntity<DHParams> getParams() {
        return ResponseEntity.ok(DHParams.getInstance());
    }
}
