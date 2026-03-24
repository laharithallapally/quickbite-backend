package com.quickbite.controller;

import com.quickbite.entity.User;
import com.quickbite.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        return   ResponseEntity.ok(userService.saveUser(user));
    }
    
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
       List<User> users = userService.getAllUsers();
       return  new ResponseEntity<>(users,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id){
        User user = userService.getUserById(id);
        return new ResponseEntity<>(user,HttpStatus.OK);

    }
    @PutMapping("/{id}")
    public  ResponseEntity<User> updateUser(@PathVariable Long id,@RequestBody User user){
       User updateUser= userService.updateUser(id,user);
       return  new ResponseEntity<>(updateUser,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
     userService.deleteUser(id);
       return new ResponseEntity<>("user deleted successfully",HttpStatus.NO_CONTENT);

    }

}
