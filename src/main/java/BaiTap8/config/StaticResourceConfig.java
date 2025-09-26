package BaiTap8.config;

import BaiTap8.constant.ConstantUploadImages;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class StaticResourceConfig implements WebMvcConfigurer {
    
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Setup directories for file uploads
        setupDirectories();
        
        // Add resource handlers for external directories
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:src/main/resources/static/images/");
                
        registry.addResourceHandler("/images/category/**")
                .addResourceLocations("file:src/main/resources/static/images/category/");
                
        registry.addResourceHandler("/images/product/**")
                .addResourceLocations("file:src/main/resources/static/images/product/");
                
        // Add resource handler for external directory defined in constants
        registry.addResourceHandler("/external-images/**")
                .addResourceLocations("file:" + ConstantUploadImages.DIR);
    }
    
    private void setupDirectories() {
        try {
            // Ensure static resource directories exist
            String[] directories = {
                "src/main/resources/static/images",
                "src/main/resources/static/images/category",
                "src/main/resources/static/images/product"
            };
            
            for (String dir : directories) {
                Path path = Paths.get(dir);
                if (!Files.exists(path)) {
                    Files.createDirectories(path);
                }
            }
            
            // Create external upload directory
            Path externalDir = Paths.get(ConstantUploadImages.DIR);
            if (!Files.exists(externalDir)) {
                Files.createDirectories(externalDir);
            }
            
            // Create a default profile image if it doesn't exist
            Path defaultProfileImage = Paths.get("src/main/resources/static/images/profile.jpg");
            if (!Files.exists(defaultProfileImage)) {
                // Copy from an existing image or create a placeholder
                if (Files.exists(Paths.get("src/main/resources/static/images/category/PTN.jpg"))) {
                    Files.copy(Paths.get("src/main/resources/static/images/category/PTN.jpg"), defaultProfileImage);
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
