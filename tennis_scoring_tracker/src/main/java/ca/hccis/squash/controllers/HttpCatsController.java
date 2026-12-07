package ca.hccis.squash.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HttpCatsController {

    @GetMapping("/http-cats")
    public String showCats(
            @RequestParam(required = false) Integer statusCode,
            Model model) {

        if (statusCode != null) {

            if (statusCode >= 100 && statusCode <= 599) {
                model.addAttribute("statusCode", statusCode);

                model.addAttribute(
                        "catUrl",
                        "https://http.cat/" + statusCode
                );

            } else {
                model.addAttribute(
                        "errorMessage",
                        "Please enter a valid HTTP status code."
                );
            }
        }

        return "httpcats";
    }
}