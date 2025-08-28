package dropbox.example.dropbox_event_tracker.service;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import dropbox.example.dropbox_event_tracker.config.DropboxProperties;
import dropbox.example.dropbox_event_tracker.exception.ApiException;
import reactor.core.publisher.Mono;

@Service
public class DropboxService {

	private final WebClient webClient;
    private final DropboxProperties props;

    public DropboxService(@Qualifier("dropboxWebClient") WebClient webClient,
                          DropboxProperties props) {
        this.webClient = webClient;
        this.props = props;
    }

    public String fetchEvents(int limit) {

        final String endpoint = "/2/team_log/get_events";

        String body = "{\"limit\":" + limit + "}";

        return webClient.post()
                .uri(endpoint)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + props.getAccessToken())
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .bodyValue(body)
                .retrieve()
                .onStatus(HttpStatusCode::isError, resp ->
                        resp.bodyToMono(String.class)
                            .flatMap(b -> Mono.error(new ApiException("Dropbox API error: " + b)))
                )
                .bodyToMono(String.class)
                .block(); 
    }
}