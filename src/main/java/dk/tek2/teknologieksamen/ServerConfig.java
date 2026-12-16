package dk.tek2.teknologieksamen;

import org.apache.catalina.connector.Connector;
import org.apache.tomcat.util.descriptor.web.SecurityCollection;
import org.apache.tomcat.util.descriptor.web.SecurityConstraint;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("https")
public class ServerConfig {

    @Bean
    public WebServerFactoryCustomizer<TomcatServletWebServerFactory> servletContainer() {
        return tomcat -> {

            tomcat.addContextCustomizers(context -> {
                SecurityConstraint sc = new SecurityConstraint();
                sc.setUserConstraint("CONFIDENTIAL");

                SecurityCollection col = new SecurityCollection();
                col.addPattern("/*");

                sc.addCollection(col);
                context.addConstraint(sc);
            });

            tomcat.addAdditionalConnectors(redirectConnector());
        };
    }

    private Connector redirectConnector() {
        Connector connector = new Connector(
                "org.apache.coyote.http11.Http11NioProtocol"
        );

        connector.setScheme("http");
        connector.setPort(8080);
        connector.setSecure(false);
        connector.setRedirectPort(443);

        return connector;
    }
}