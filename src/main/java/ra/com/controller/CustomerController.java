package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.com.model.dto.CustomerAdd;
import ra.com.model.entity.Customer;
import ra.com.model.service.ICustomerService;

import javax.validation.Valid;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private ICustomerService customerService;

    @GetMapping
    public String getCustomers(Model model) {
        model.addAttribute("customers", customerService.findAll());
        return "customer/listCustomer";
    }

    @GetMapping("/add")
    public String getFormAddCustomer(Model model) {
        model.addAttribute("customer", new CustomerAdd());
        return "customer/addCustomer";
    }

    @PostMapping("/add")
    public String addCustomer(
             @ModelAttribute("customer") CustomerAdd customer,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("customer", customer);
            return "customer/addCustomer";
        }

        if (customerService.save(customer)) {
            redirectAttributes.addFlashAttribute("message", "Thêm mới khách hàng thành công!");
        } else {
            redirectAttributes.addFlashAttribute("message", "Thêm mới khách hành thất bại!");
        }
        return "redirect:/customers";
    }
}
