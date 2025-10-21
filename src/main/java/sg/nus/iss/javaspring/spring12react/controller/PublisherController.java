package sg.nus.iss.javaspring.spring12react.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class PublisherController {
    @GetMapping(value = "/publishAndPrintInteger")
    public String publishAndPrintInteger() {
        Flux<Integer> Integerflux = Flux.just(1, 2, 3, 4, 5);
        Integerflux.subscribe(data ->System.out.println("打印数据" + data));
        return "done";
    }
    @GetMapping(value = "/publishAndPrintInteger",produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Integer> publishInteger() {
    return Flux.just(1,2,3,4,5);
    }
    @GetMapping(value = "/publishNames",produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> publishString() {
        return Flux.just("Imp","Ming","Ning","Jackeylove");
    }
}
