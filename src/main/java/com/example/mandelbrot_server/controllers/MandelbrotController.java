package com.example.mandelbrot_server.controllers;

import com.example.mandelbrot_server.models.RequestData;
import com.example.mandelbrot_server.models.ResponseData;
import com.example.mandelbrot_server.services.MandelbrotService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class MandelbrotController {
    @PostMapping("/calculate")
    public ResponseData calculate(@RequestBody RequestData request) {
        return MandelbrotService.generate(request);
    }
}