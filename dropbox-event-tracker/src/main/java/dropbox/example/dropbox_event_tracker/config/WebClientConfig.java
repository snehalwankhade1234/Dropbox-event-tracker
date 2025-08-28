package dropbox.example.dropbox_event_tracker.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
	
    @Bean("dropboxWebClient")
    public WebClient dropboxWebClient(WebClient.Builder builder, DropboxProperties props) {
       
        return builder.baseUrl(props.getApiBaseUrl()).build();
    }
}
                          
