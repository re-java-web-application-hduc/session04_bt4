package com.restaurant.bai4.controller;

import com.restaurant.bai4.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
//1. Bản thiết kế luồng I/O
//Input (URL):
//        /bai4/products?category=chay&limit=10
//        → category, limit (Query String)
//Controller:
//Nhận dữ liệu bằng @RequestParam
//→ Đẩy vào ModelMap với key:
//        "category"
//        "limit"
//        "message"
//View:
//File: productList.jsp
//→ Hiển thị bằng ${category}, ${limit}, ${message}
@Controller
@RequestMapping("/bai4/menu")
public class Legacycontroller {
    private final OrderService orderService;
    @Autowired
    public Legacycontroller(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    @ResponseBody
    public String getAllOrrders(){
        return orderService.getAllOrders();
    }
    @GetMapping("/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable Long id){
        return orderService.getOrderById(id);
    }

    @PostMapping
    @ResponseBody
    public String createOrder() {
        return "Them don hang moi thanh cong";
    }

    @GetMapping("/filter")
    @ResponseBody
    public String getMenu(
            @RequestParam(defaultValue = "chay") String category) {

        return "Thuc don: " + category;
    }
}
