package com.FoodStore.FoodBank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.FoodStore.FoodBank.entity.Contributor;
import com.FoodStore.FoodBank.entity.Feedback;
import com.FoodStore.FoodBank.entity.Food;
import com.FoodStore.FoodBank.entity.FoodTriggerLog;
import com.FoodStore.FoodBank.entity.MyFoodList;
import com.FoodStore.FoodBank.repository.ContributorRepository;
import com.FoodStore.FoodBank.repository.FeedbackRepository;
import com.FoodStore.FoodBank.repository.FoodTriggerLogRepository;
import com.FoodStore.FoodBank.service.FoodService;
import com.FoodStore.FoodBank.service.MyFoodServiceList;
import com.FoodStore.FoodBank.service.TriggerLogService;

@Controller
public class FoodController {
    @Autowired
    private FoodService service;


    @Autowired
    private MyFoodServiceList myFoodService;
    
    @Autowired
    private TriggerLogService triggerLogService;
    
    @Autowired
    private FeedbackRepository feedbackRepository;
    
    @Autowired
    private ContributorRepository contributorRepository;



    // Home page
    @GetMapping("/")
    public String home() {
        return "home";
    }

    // Food register page
    @GetMapping("/food_register")
    public String foodRegister() {
        return "foodRegister";
    }

    // Get all available foods
    @GetMapping("/available_foods")
    public ModelAndView getAllFood() {
        List<Food> list = service.getAllFood();
        return new ModelAndView("foodList", "food", list);
    }

    // Save new food item
    @PostMapping("/save")
    public String addFood(@ModelAttribute Food f) {
        service.save(f);
        return "redirect:/available_foods";
    }

    // Get foods added by the user
    @GetMapping("/my_foods")
    public String getMyFoods(Model model) {
        List<MyFoodList> list = myFoodService.getALLMyFoods();
        model.addAttribute("food", list);
        return "myFoods";
    }

    // Add food to user's list
    @RequestMapping("/mylist/{food_Id}")
    public String getMyList(@PathVariable("food_Id") int food_Id) {
        Food f = service.getFoodById(food_Id);
        MyFoodList mb = new MyFoodList(f.getFood_Id(), f.getFood_Name(), f.getFood_Quantity(), f.getFood_Store_Date());
        myFoodService.saveMyFoods(mb);
        return "redirect:/my_foods";
    }
    @RequestMapping("/editFood/{food_Id}")
    public String editFood(@PathVariable("food_Id") int food_Id,Model model) {
    	Food f = service.getFoodById(food_Id);
    	model.addAttribute("food",f);
    	service.getFoodById(food_Id);
    	return "bookEdit";
    }
    
    @RequestMapping("/deleteFood/{food_Id}")
	public String deleteBook(@PathVariable("food_Id")int food_Id) {
		service.deleteById(food_Id);
		return "redirect:/available_foods";
	}
    
    @GetMapping("/trigger-logs")
    public String showTriggerLogs(Model model) {
        List<FoodTriggerLog> logs = triggerLogService.getAllLogs();
        model.addAttribute("logs", logs);  // Passing logs to Thymeleaf template
        return "trigger-logs";  // This corresponds to the Thymeleaf HTML page (trigger-logs.html)
    }
    
    @GetMapping("/feedback")
    public String showFeedbackForm(Model model) {
        model.addAttribute("feedback", new Feedback());
        return "feedback-form";
    }

    @PostMapping("/submit-feedback")
    public String submitFeedback(@ModelAttribute Feedback feedback, Model model) {
        feedbackRepository.save(feedback);
        model.addAttribute("message", "Thank you for your feedback!");
        return "feedback-form";
    }

    @GetMapping("/all-feedback")
    public String showAllFeedback(Model model) {
        model.addAttribute("feedbackList", feedbackRepository.findAll());
        return "feedback_list";
    }
    // Display the form to add a contributor
    @GetMapping("/contributors/add")
    public String showAddContributorForm() {
        return "contributor-form"; // This is the Thymeleaf template for the form
    }

    // Display contributor list
    @GetMapping("/contributors")
    public String getContributors(Model model) {
        model.addAttribute("contributors", contributorRepository.findAll());
        return "contributor-list"; // Render the list of contributors
    }

    // Display form to add new contributor
    @GetMapping("/contributors-form")
    public String showContributorForm() {
        return "contributor-form"; // Render the form to add a new contributor
    }

    // Handle form submission to add a new contributor
    @PostMapping("/contributors")
    public String addContributor(@RequestParam("name") String name, 
                                  @RequestParam("contactInfo") String contactInfo) {
        Contributor contributor = new Contributor();
        contributor.setName(name);
        contributor.setContactInfo(contactInfo);

        contributorRepository.save(contributor); // Save the contributor to the database

        return "redirect:/contributors"; // Redirect to the list of contributors after submission
    }
   


    
   
}
