package com.example.recipetproject.Controller;
import com.example.recipetproject.Dto.CategoryDto;
import com.example.recipetproject.Dto.UserDto;
import com.example.recipetproject.Repository.UserRepository;
import com.example.recipetproject.Service.MapStructImp;
import com.example.recipetproject.model.User1;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/user")
public class UserController {
    private final UserRepository userRepository;
    private final MapStructImp mapStructImp;

    public UserController(UserRepository userRepository, MapStructImp mapStructImp) {
        this.userRepository = userRepository;
        this.mapStructImp = mapStructImp;
    }
  @GetMapping("/getALL")
  public List<User1> getAll()
   {
     return userRepository.findAll();
   }
  @GetMapping("/getALLDto")
  public List<UserDto> getAllDto()
  {
        return mapStructImp.toUserDto(userRepository.findAll());
  }
   @PostMapping("/post")
   public User1 addUser(@RequestBody User1 user)
   {
       User1 newUser=userRepository.save(user);
        return newUser;

   }
    @PostMapping("/postDto")
    public UserDto addUserDto(@RequestBody UserDto userDto) {
        User1 user = mapStructImp.toUser(userDto);
        User1 saved = userRepository.save(user);
        return mapStructImp.toUserDto(saved);
    }


}
