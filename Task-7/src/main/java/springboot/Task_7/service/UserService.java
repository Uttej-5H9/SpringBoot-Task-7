package springboot.Task_7.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springboot.Task_7.dto.UserSummaryDTO;
import springboot.Task_7.repository.UserRepository;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<UserSummaryDTO> getUserSummaries() {
        return userRepository.findAllUserSummaries();
    }
}

