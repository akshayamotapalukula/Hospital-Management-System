
package com.hospital.controller;

import com.hospital.model.Bill;
import com.hospital.service.BillService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bills")
public class BillController {

    private final BillService billService;

    public BillController(BillService billService) {
        this.billService = billService;
    }

    @GetMapping
    public String getAllBills(Model model) {
        model.addAttribute("bills", billService.getAllBills());
        return "bills/list";
    }

    @GetMapping("/new")
    public String showBillForm(Model model) {
        model.addAttribute("bill", new Bill());
        return "bills/register";
    }

    @PostMapping("/save")
    public String saveBill(@ModelAttribute Bill bill) {
        billService.saveBill(bill);
        return "redirect:/bills";
    }

    @PostMapping("/delete/{id}")
    public String deleteBill(@PathVariable Long id) {
        billService.deleteBill(id);
        return "redirect:/bills";
    }
}
