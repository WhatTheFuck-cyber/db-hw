package github.WTFc;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;

/**
 * Spring Boot 项目主启动类
 * 作用：作为项目入口，负责启动Spring Boot应用，并配置核心扫描规则、初始化逻辑
 */
@SpringBootApplication // 核心注解，组合了多个关键注解，是Spring Boot应用的标志
@MapperScan("github.WTFc.mapper") // MyBatis注解：指定Mapper接口所在的包路径，自动扫描并创建代理对象
public class Application {

    /**
     * 项目主入口方法
     * @param args 命令行参数（启动时传入的参数，如--server.port=8081）
     */
    public static void main(String[] args) {
        // 启动Spring Boot应用：加载上下文、初始化Bean、启动内嵌服务器（如Tomcat）
        SpringApplication.run(Application.class, args);
    }

    /**
     * 配置CommandLineRunner类型的Bean，项目启动完成后自动执行该逻辑
     * 作用：测试数据库连接是否正常，启动时快速验证数据源配置
     * @param dataSource Spring Boot自动配置的数据源（由application.yml/properties中的数据库配置生成）
     * @return CommandLineRunner实例，其run方法会在项目启动后执行
     */
    @Bean
    public CommandLineRunner testDbConnection(DataSource dataSource) {
        // 返回Lambda表达式实现CommandLineRunner的run方法
        return args -> {
            // 尝试获取数据库连接：使用try-with-resources语法，自动关闭Connection（无需手动close）
            try (Connection conn = dataSource.getConnection()) {
                // 数据库连接成功时的控制台打印
                System.out.println("✅ 数据库连接成功！");

                // 获取数据库元数据，打印关键信息（便于排查连接的数据库信息）
                DatabaseMetaData metaData = conn.getMetaData();
                System.out.println("📌 数据库URL：" + metaData.getURL()); // 打印连接的数据库地址
                System.out.println("📌 数据库用户名：" + metaData.getUserName()); // 打印连接的数据库用户名
                System.out.println("📌 数据库驱动版本：" + metaData.getDriverVersion()); // 补充打印驱动版本，便于排查版本问题
            } catch (Exception e) {
                // 数据库连接失败时的控制台打印
                System.err.println("❌ 数据库连接失败：" + e.getMessage()); // 打印失败原因
                e.printStackTrace(); // 打印完整异常栈，便于定位具体错误（如密码错误、地址错误、驱动缺失等）
            }
        };
    }
}