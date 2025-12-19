package rnd.dev.starmw.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import rnd.dev.starmw.service.HelloWorldService;
import rnd.dev.starmw.configuration.AppInfoProperties;

import static rnd.dev.starmw.constant.Constants.HELLO_URL;

@RestController
public class SolarSystemController extends AbstractController {

    private final HelloWorldService helloWorldService;
    private final AppInfoProperties appInfoProperties;

    public SolarSystemController(HelloWorldService helloWorldService, AppInfoProperties appInfoProperties) {
        this.helloWorldService = helloWorldService;
        this.appInfoProperties = appInfoProperties;
    }

    @GetMapping(HELLO_URL)
    public String index() {
        return appInfoProperties.getUsername();
    }
}
