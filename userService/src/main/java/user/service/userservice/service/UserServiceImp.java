package user.service.userservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import user.service.userservice.Exception.ResourceNotFoundException;
import user.service.userservice.entity.User;
import user.service.userservice.repository.UserRepository;

import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImp  implements  UserService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public User saveUser(User user) {

        String randomUserId=UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {
        return userRepository.findById(userId).orElseThrow(()->
                new ResourceNotFoundException("User Not Found : -" + userId));
    }
}
