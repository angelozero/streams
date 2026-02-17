package com.angelozero.stream;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@RestController
public class Controller {

    private final Service service = new Service();

    @GetMapping("normal")
    public List<Data> get() {
        return service.getData();
    }

    @GetMapping("stream")
    public StreamingResponseBody get(HttpServletResponse response) {
        response.setContentType("text/event-stream");

        return outputStream -> {
            service.getData().forEach(data -> {
                try {
                    var json = new ObjectMapper().writeValueAsString(data) + "\n";
                    outputStream.write(json.getBytes());
                    outputStream.flush();
                } catch (Exception ex) {
                    throw new RuntimeException(ex.getMessage());
                }
            });
        };
    }
}
