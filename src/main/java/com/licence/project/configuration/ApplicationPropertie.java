package com.licence.project.configuration;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
@ConfigurationProperties(prefix = "application", ignoreUnknownFields = false)

public class ApplicationPropertie {

    private final Upload upload = new Upload();
    private final Security security = new Security();
    private final Resources resources = new Resources();

    @Getter
    @Setter
    public static class Upload {
        private String resourcesServerStore;
        private String resourcesServerStoreUrl;
    }


    public Resources getResources() {
        return resources;
    }

    public static class Resources {
        private String locationExcelFile;
        private String locationPdfFile;
        private Resources() {}
        public String getLocationExcelFile() {
            return locationExcelFile;
        }
        public void setLocationExcelFile(String locationExcelFile) {
            this.locationExcelFile = locationExcelFile;
        }
        public String getLocationPdfFile() {
            return locationPdfFile;
        }
        public void setLocationPdfFile(String locationPdfFile) {
            this.locationPdfFile = locationPdfFile;
        }
    }

    @Getter
    @Setter
    public static class Security {
        private final Jwt jwt = new Jwt();

        @Getter
        @Setter
        public static class Jwt {
            private final RefreshToken refreshToken = new RefreshToken();
            private String secretKey;
            private long expiration;

            @Getter
            @Setter
            public static class RefreshToken {
                private long expiration;
            }
        }
    }
}