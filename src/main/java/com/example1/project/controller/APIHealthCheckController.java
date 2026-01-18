package com.example1.project.controller;


import com.example1.project.dto.ResponseDto;
import com.example1.project.util.Constant;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@Tag(name = "APIHealthCheckController", description = "APIHealthCheckController APIs")
public class APIHealthCheckController  {
    @GetMapping("/")
    public ResponseEntity<ResponseDto> getHealthCheck() {
        return checkStatus();
    }
    @GetMapping("/health")
    public ResponseEntity<ResponseDto> getHealthCheckStatus() {
        return checkStatus();
    }

    private static ResponseEntity<ResponseDto> checkStatus() {
        ResponseDto retObj = new ResponseDto();
        return ResponseEntity.ok(ResponseDto.builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage(Constant.RESPONSE_MESSAGE_SUCCESS)
                .responseObject(retObj)
                .build());
    }
}
