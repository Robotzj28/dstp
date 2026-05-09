package com.ruoyi.dev.test;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
        "com.ruoyi.dev",
        "com.ruoyi.common",
        "com.ruoyi.system"
})
@MapperScan("com.ruoyi.dev.mapper")
public class DevTestApplication {
}