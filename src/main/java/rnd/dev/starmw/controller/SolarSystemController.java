package rnd.dev.starmw.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import rnd.dev.starmw.service.HelloWorldService;

import static rnd.dev.starmw.constant.Constants.HELLO_URL;

@RestController
public class SolarSystemController extends AbstractController {

    private final HelloWorldService helloWorldService;

    public SolarSystemController(HelloWorldService helloWorldService) {
        this.helloWorldService = helloWorldService;
    }

    @GetMapping(HELLO_URL)
    public String index() {
        return helloWorldService.sayHello();
    }
}
