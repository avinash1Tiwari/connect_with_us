package com.avinash.linkedIn.common_module.controlllers;

import com.avinash.linkedIn.common_module.exception.BaseException;
import com.avinash.linkedIn.common_module.exception.ResourceNotFoundException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {


    @GetMapping("/get")
    public String checkHealth()
    {
        return "CHECKING HEALTH";
    }

@GetMapping("/checkException")
    public String checkException()
{
    throw new RuntimeException("something went wrong");
}


    @GetMapping("/checkException1")
    public String checkException1()
    {
        throw new BaseException("R_002");
    }
}
