package net.nikhilDigest.JournalApp1.Controller;

import net.nikhilDigest.JournalApp1.Repository.UserRepository;
import net.nikhilDigest.JournalApp1.Service.UserService;
import net.nikhilDigest.JournalApp1.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

        @Autowired
        private UserService userService;

        @Autowired
        private UserRepository userRepository;

        @PutMapping
        public ResponseEntity<?> updateUser(@RequestBody User user){
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();
            // yaha par hamne har ek alag user ke liye basic auth lagaya.
            // user apna username aur password dalkar basic auth se bhejega agar dono matching huye to aap get kar sakte ho  nhi to fobidden aa jayea.

            User userInDb = userService.findByUserName(userName);
                userInDb.setUserName(user.getUserName());
                userInDb.setPassword(user.getPassword());
                userService.saveNewUser(userInDb);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

//        @DeleteMapping
//        public ResponseEntity<?> deleteUserById(){
//            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//            userRepository.deleteByUserName(authentication.getName());
//            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//        }



}
