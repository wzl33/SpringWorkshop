package sg.nus.iss.javaspring.spring12react_subscriber.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@RestController
public class SubscriberController {
    private final WebClient webClient;
    public SubscriberController(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://localhost:8080").build();
    }
    @GetMapping("/subscribeNames")
    public void subscribeToNames() {
        Flux<String> nameFlux=webClient.get()
                .uri("/publishNames")
                .accept(MediaType.TEXT_EVENT_STREAM)
                .retrieve()
                .bodyToFlux(String.class);
        nameFlux.subscribe(name->System.out.println("Subscribed 1 received "+name),
                Throwable::printStackTrace,
                () -> System.out.println("Subscription Complete ")
        );

    }
}
