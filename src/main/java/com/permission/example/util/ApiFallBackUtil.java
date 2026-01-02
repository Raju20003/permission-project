package com.permission.example.util;

import com.permission.example.dto.Response.MessageResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiFallBackUtil {

    @RequestMapping(path = "api/**", method = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
    public ResponseEntity<MessageResponse> handleInvalidApiPath() {
        String response = "Invalid API path accessed, Please enter valid endpoint";
        return new ResponseEntity(new MessageResponse(false,HttpStatus.BAD_REQUEST, response), HttpStatus.BAD_REQUEST);
    }
}