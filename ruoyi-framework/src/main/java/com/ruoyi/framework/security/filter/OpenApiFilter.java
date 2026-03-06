package com.ruoyi.framework.security.filter;

import com.ruoyi.common.utils.StringUtils;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class OpenApiFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;
        // 检查请求路径是否为 /open
        if (httpRequest.getRequestURI().startsWith("/open")) {
            if (StringUtils.isEmpty(httpRequest.getHeader("appid"))
                    ||StringUtils.isEmpty(httpRequest.getHeader("sign"))
                    ||StringUtils.isEmpty(httpRequest.getHeader("appsign"))
                    ||StringUtils.isEmpty(httpRequest.getHeader("nonce"))
                    ||StringUtils.isEmpty(httpRequest.getHeader("timestamp"))) {
                httpResponse.setCharacterEncoding("UTF-8");
                httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                httpResponse.setHeader("Content-Type", "application/json;charset=UTF-8");
                httpResponse.setContentType("application/json");
                PrintWriter writer = httpResponse.getWriter();
                String json = "{\"msg\": \"请先注册\",\"msg\": 401}";
                writer.print(json);
                writer.flush();
                return; // 终止过滤链
            }
        }
        filterChain.doFilter(servletRequest,servletResponse);
    }

}
