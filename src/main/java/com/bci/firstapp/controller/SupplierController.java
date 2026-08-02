package com.bci.firstapp.controller;

import com.bci.firstapp.model.Supplier;
import com.bci.firstapp.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @GetMapping("")
    public String viewHomePage(Model model) {
        model.addAttribute("listSuppliers", supplierService.getAllSuppliers());
        return "suppliers";
    }

    @GetMapping("/showNewSupplierForm")
    public String showNewSupplierForm(Model model) {
        Supplier supplier = new Supplier();
        model.addAttribute("supplier", supplier);
        return "new_supplier";
    }

    @PostMapping("/saveSupplier")
    public String saveSupplier(@Valid @ModelAttribute("supplier") Supplier supplier, BindingResult result) {
        if (result.hasErrors()) {
            return "new_supplier";
        }
        supplierService.saveSupplier(supplier);
        return "redirect:/suppliers";
    }

    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") Long id, Model model) {
        Supplier supplier = supplierService.getSupplierById(id);
        model.addAttribute("supplier", supplier);
        return "update_supplier";
    }

    @GetMapping("/deleteSupplier/{id}")
    public String deleteSupplier(@PathVariable(value = "id") Long id) {
        this.supplierService.deleteSupplierById(id);
        return "redirect:/suppliers";
    }
}