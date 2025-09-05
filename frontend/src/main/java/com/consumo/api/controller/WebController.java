package com.consumo.api.controller;

import com.consumo.api.dto.FoodDTO;
import com.consumo.api.dto.RestaurantDTO;
import com.consumo.api.dto.UserDTO;
import com.consumo.api.service.DeliveryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class WebController {
    
    private final DeliveryService deliveryService;

    public WebController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("title", "Pizzaria Bella Vista - Início");
        return "index";
    }

    @GetMapping("/cardapio")
    public String cardapio(Model model) {
        try {
            List<FoodDTO> foods = deliveryService.getAllFoods();
            model.addAttribute("foods", foods);
            model.addAttribute("title", "Cardápio - Pizzaria Bella Vista");
        } catch (Exception e) {
            model.addAttribute("error", "Erro ao carregar cardápio: " + e.getMessage());
            model.addAttribute("foods", null);
        }
        return "cardapio";
    }

    @GetMapping("/cardapio/{id}")
    public String foodDetail(@PathVariable Long id, Model model) {
        try {
            FoodDTO food = deliveryService.getFoodById(id);
            model.addAttribute("food", food);
            model.addAttribute("title", food.getName() + " - Pizzaria Bella Vista");
        } catch (Exception e) {
            model.addAttribute("error", "Erro ao carregar detalhes do prato: " + e.getMessage());
            model.addAttribute("food", null);
        }
        return "food-detail";
    }

    @GetMapping("/restaurantes")
    public String restaurantes(Model model) {
        try {
            List<RestaurantDTO> restaurants = deliveryService.getAllRestaurants();
            model.addAttribute("restaurants", restaurants);
            model.addAttribute("title", "Restaurantes - Pizzaria Bella Vista");
        } catch (Exception e) {
            model.addAttribute("error", "Erro ao carregar restaurantes: " + e.getMessage());
            model.addAttribute("restaurants", null);
        }
        return "restaurantes";
    }

    @GetMapping("/restaurantes/{id}")
    public String restaurantDetail(@PathVariable Long id, Model model) {
        try {
            RestaurantDTO restaurant = deliveryService.getRestaurantById(id);
            model.addAttribute("restaurant", restaurant);
            model.addAttribute("title", restaurant.getName() + " - Pizzaria Bella Vista");
        } catch (Exception e) {
            model.addAttribute("error", "Erro ao carregar detalhes do restaurante: " + e.getMessage());
            model.addAttribute("restaurant", null);
        }
        return "restaurant-detail";
    }

    @GetMapping("/usuarios")
    public String usuarios(Model model) {
        try {
            List<UserDTO> users = deliveryService.getAllUsers();
            model.addAttribute("users", users);
            model.addAttribute("title", "Usuários - Pizzaria Bella Vista");
        } catch (Exception e) {
            model.addAttribute("error", "Erro ao carregar usuários: " + e.getMessage());
            model.addAttribute("users", null);
        }
        return "usuarios";
    }

    @GetMapping("/usuarios/{id}")
    public String userDetail(@PathVariable Long id, Model model) {
        try {
            UserDTO user = deliveryService.getUserById(id);
            model.addAttribute("user", user);
            model.addAttribute("title", user.getName() + " - Pizzaria Bella Vista");
        } catch (Exception e) {
            model.addAttribute("error", "Erro ao carregar detalhes do usuário: " + e.getMessage());
            model.addAttribute("user", null);
        }
        return "user-detail";
    }
}

