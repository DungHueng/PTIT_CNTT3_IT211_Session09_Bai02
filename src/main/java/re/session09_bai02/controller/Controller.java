package re.session09_bai02.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import re.session09_bai02.service.DemoService;

@RestController
@RequestMapping("/demo")
public class Controller {
    private final DemoService demoService;

    public Controller(DemoService demoService) {
        this.demoService = demoService;
    }

    @PostMapping("/apply")
    public String applyDiscount(@RequestParam String userId,
                                @RequestParam String code) {
        return demoService.applyDiscount(userId, code);
    }
}
