package pard.clback.user.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pard.clback.user.dto.UserRequestDto;
import pard.clback.user.entity.User;
import pard.clback.user.repo.UserRepo;

import java.util.*;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;

    public void save(UserRequestDto.CreateUser req){
        User user = User.builder()
                .name(req.getUser_name())
                .part(req.getPard_part())
                .age(req.getUser_age())
                .build();
        userRepo.save(user);
    }

    public List<User> readUser(String part){
        if(Objects.equals(part,"all")){
            return userRepo.findAll();
        }
        else {
            return userRepo.findByPart(part);
        }
    }

    public void update(Long id, UserRequestDto.CreateUser req){
        User user = userRepo.findById(id).orElseThrow(RuntimeException::new);
        user.update(req.getUser_name(),req.getUser_age(), req.getPard_part());
        userRepo.save(user);
    }

    public void deleteUser(Long id){
        userRepo.deleteById(id);
    }

}
