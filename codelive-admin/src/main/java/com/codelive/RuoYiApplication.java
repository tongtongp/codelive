package com.codelive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * 启动程序
 * 
 * @author ruoyi
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class RuoYiApplication
{
    public static void main(String[] args)
    {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(RuoYiApplication.class, args);
        System.out.println("(ฅ>ω<*ฅ) CodeLive 已准备就绪，开启你的成长冒险吧！");
        System.out.println(
                "  ／人◕ ‿‿ ◕人＼   欢迎来到 CodeLive 世界！ \n" +
                        "          ╭──────────────╮ \n" +
                        "          │ ✨ 学习 ✔    │ \n" +
                        "          │ ⭐ 升级 ✔    │ \n" +
                        "          │ 💻 实战 ✔    │ \n" +
                        "          │ 🚀 成长 ✔    │ \n" +
                        "          ╰──────────────╯ \n"
        );

    }
}
