package github.WTFc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * 跨域（CORS）配置类
 * 作用：解决前端页面从不同域名/端口访问后端API时的跨域限制问题
 * CORS（Cross-Origin Resource Sharing）：跨域资源共享，是W3C标准，允许浏览器向跨源服务器发送XMLHttpRequest请求
 */
@Configuration
public class CorsConfig {

    /**
     * 配置并注册跨域过滤器CorsFilter
     * @Bean 注解：将该方法返回的CorsFilter对象交由Spring容器管理，成为全局生效的Bean
     * @return 跨域过滤器实例
     */
    @Bean
    public CorsFilter corsFilter() {
        // 1. 创建CorsConfiguration对象，封装跨域配置规则
        CorsConfiguration config = new CorsConfiguration();

        // 1.1 允许的跨域来源（开发环境）
        // addAllowedOriginPattern：替代已过时的addAllowedOrigin，支持通配符*，更安全灵活
        // 生产环境建议替换为具体域名，如"http://localhost:8080"、"https://your-frontend.com"，避免全开放
        config.addAllowedOriginPattern("*");

        // 1.2 允许跨域请求携带凭证（Cookie、JWT Token、Session等）
        // 注意：若设为true，allowedOrigin不能用*（必须用originPattern），否则浏览器会报错
        config.setAllowCredentials(true);

        // 1.3 允许的请求头（如Content-Type、Authorization、Token等）
        // * 表示允许所有请求头，也可指定具体头：如config.addAllowedHeader("Authorization")
        config.addAllowedHeader("*");

        // 1.4 允许的HTTP请求方法（GET/POST/PUT/DELETE/OPTIONS等）
        // * 表示允许所有方法，也可指定具体方法：如config.addAllowedMethod("GET")
        config.addAllowedMethod("*");

        // 1.5 暴露给前端的响应头
        // 默认情况下，前端只能获取有限的响应头（如Cache-Control、Content-Type），
        // 若前端需要获取自定义/特殊响应头（如Content-Disposition，用于文件下载），需显式暴露
        config.addExposedHeader("Content-Disposition");

        // 2. 创建基于URL的跨域配置源，用于将跨域规则绑定到具体的URL路径
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

        // 3. 注册跨域配置规则：对所有URL路径（/**）应用上述跨域配置
        // /** 表示匹配项目下所有接口路径，也可指定特定路径：如"/api/**"
        source.registerCorsConfiguration("/**", config);

        // 4. 创建并返回跨域过滤器，Spring会自动将该过滤器加入请求链路，全局生效
        return new CorsFilter(source);
    }
}