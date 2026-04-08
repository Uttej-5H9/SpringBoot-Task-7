package springboot.Task_7.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springboot.Task_7.dto.UserSummaryDTO;
import springboot.Task_7.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/summaries")
    public List<UserSummaryDTO> getUserSummaries() {
        return userService.getUserSummaries();
    }
}

