package macrotracker;


import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll(){
        return userRepository.findAll();
    }

    public User findByName(String name){
        return userRepository.findByNameIgnoreCase(name);
    }

    public User createUser(String name, double weightKg, double heightCm, int age, Gender gender, ActivityLevel activityLevel) {
        User newUser = new User(name, weightKg, heightCm, age, gender, activityLevel);
        return userRepository.save(newUser);
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }



}
