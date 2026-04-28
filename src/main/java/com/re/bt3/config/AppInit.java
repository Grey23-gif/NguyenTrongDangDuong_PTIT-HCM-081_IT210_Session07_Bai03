package com.re.bt3.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInit extends AbstractAnnotationConfigDispatcherServletInitializer {
    private static final String UPLOAD_LOCATION = "C:/RikkeiFood_Temp/";

    @Override
    protected Class<?> @Nullable [] getRootConfigClasses() {
        return null;
    }

    @Override
    protected Class<?> @Nullable [] getServletConfigClasses() {
        return new Class[] {AppConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[] {"/"};
    }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        long maxFileSize = 5 * 1024 * 1024;
        long maxRequestSize = 10 * 1024 * 1024;
        int fileSizeThreshold = 0;

        MultipartConfigElement multipartConfigElement =
                new MultipartConfigElement(
                        UPLOAD_LOCATION,
                        maxFileSize,
                        maxRequestSize,
                        fileSizeThreshold
                );

        registration.setMultipartConfig(multipartConfigElement);
    }
}
