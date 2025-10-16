package com.infotech.app.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value = "/users")
public class UserController {
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
//	@Autowired
//	private UserService userService;

//	@GetMapping(value = "/createuser")
//	public ModelAndView createUserView() {
//		ModelAndView modelAndView = new ModelAndView("createuser");
//		modelAndView.addObject("user", new User());
//		modelAndView.addObject("allProfiles", getProfiles());
//		return modelAndView;
//	}
//
//	@PostMapping("/createuser")
//	public ModelAndView createUser(@Valid User user, BindingResult result) {
//		ModelAndView modelAndView = new ModelAndView();
//		if (result.hasErrors()) {
//			logger.info("Validation errors while submitting form.");
//			modelAndView.setViewName("createuser");
//			modelAndView.addObject("user", user);
//			modelAndView.addObject("allProfiles", getProfiles());
//			return modelAndView;
//		}
//		userService.addUser(user);
//		modelAndView.addObject("allUsers", userService.getAllUsers());
//		modelAndView.setViewName("userinfo");
//		logger.info("Form submitted successfully.");
//		return modelAndView;
//	}

    @GetMapping
    public List<String> getProfiles() {
        List<String> list = new ArrayList<>();
        list.add("Associate");
        list.add("AVP");
        list.add("VP");
        list.add("Director");
        return list;
    }

}
