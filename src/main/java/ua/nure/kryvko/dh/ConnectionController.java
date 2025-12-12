package ua.nure.kryvko.dh;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;

@RequestMapping("/")
@RestController
public class ConnectionController {
    record DHParamsResponse(BigInteger p, BigInteger g) {}
    @RequestMapping("params")
    ResponseEntity<DHParams> getParams() {
        return ResponseEntity.ok(DHParams.getInstance());
    }
}
