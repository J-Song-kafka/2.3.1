package web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import web.dao.UserDaoImpl;
import web.model.User;
import web.service.UserService;

import java.util.List;

@Controller
@RequestMapping("/people")
public class PeopleController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String allUsers(Model model) { // получаем всех Юзеров
        List<User> users = userService.getUsers();
        System.out.println(users);
        model.addAttribute("users", users);
        return "users";
    }
    @GetMapping("/show")
    public String idUsers(@RequestParam(value = "id", required = false) Integer id, Model model) { // получим одного Юзера по id
        model.addAttribute("user", userService.getUser(id));
        return "user";
    }
    @GetMapping("/new")
    public String newUser(Model model) {
        model.addAttribute("user", new User());
        return "newUser";
    }
    @PostMapping()
    public String createUser(@ModelAttribute("user") User user) {
        userService.saveUser(user);
        return "redirect:/people";
    }
    @GetMapping("/edit")
    public String editUser(@RequestParam(value = "id", required = false) Integer id, Model model) {
        model.addAttribute("user", userService.getUser(id));
        return "editUser";
    }
    @PostMapping("/update") //???
    public String updateUser(@ModelAttribute("user") User user, @RequestParam(value = "id", required = false) Integer id, Model model) {
        userService.updateUser(user);
        return "redirect:/people";
    }
    @PostMapping("/delete") // ???
    public String deleteUser(@RequestParam(value = "id", required = false) Integer id) {
        userService.deleteUser(id);
        return "redirect:/people";
    }
}
