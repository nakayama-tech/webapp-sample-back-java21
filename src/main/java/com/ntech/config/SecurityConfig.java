package com.ntech.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/**
 * SpringSecurity設定クラス
 * ログイン画面を消す、CORS設定を追加
 * 
 * @author AkiraNakayama
 */
@Configuration
public class SecurityConfig {
    /**
     * フィルターチェーン設定
     * @param http
     * @return
     * @throws Exception
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable());

        return http.build();
    }

    /**
     * CORS設定
     * Vue/React等のフロントエンドからのアクセスを許可する
     * @return
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        // ▼ 許可するオリジン（ローカル開発向け）
        config.setAllowedOrigins(List.of(
                "http://localhost:5173",  // Vite
                "http://localhost:3000"   // React等
        ));

        // ▼ 必須（GET/POST/PUT/DELETEなど）
        config.setAllowedMethods(List.of("*"));
        // ▼ リクエストヘッダを許可
        config.setAllowedHeaders(List.of("*"));
        // ▼ Cookie / Authorization ヘッダを許可したい場合
        config.setAllowCredentials(true);
        // ▼ レスポンスヘッダ許可
        config.setExposedHeaders(List.of("*"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
