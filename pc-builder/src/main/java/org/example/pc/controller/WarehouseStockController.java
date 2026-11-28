package org.example.pc.controller;

import org.example.pc.model.WarehouseStockModel;
import org.example.pc.model.WarehouseModel;
import org.example.pc.model.ProductModel;
import org.example.pc.service.WarehouseStockService;
import org.example.pc.service.WarehouseService;
import org.example.pc.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.access.prepost.PreAuthorize;

@Controller
@PreAuthorize("hasAnyAuthority('ADMIN', 'MANAGER', 'STOCK_KEEPER', 'USER')")
public class WarehouseStockController {

    @Autowired
    private WarehouseStockService warehouseStockService;

    @Autowired
    private WarehouseService warehouseService;

    @Autowired
    private ProductService productService;

    @GetMapping("/warehouse-stock")
    public String allStocks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        var stockPage = warehouseStockService.findAll(PageRequest.of(page, size));

        model.addAttribute("stocks", stockPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("totalPages", stockPage.getTotalPages());
        model.addAttribute("warehouses", warehouseService.findAll(PageRequest.of(0, 100)).getContent());
        model.addAttribute("products", productService.findAll(PageRequest.of(0, 100)).getContent());
        model.addAttribute("stock", new WarehouseStockModel());
        return "warehouseStockList";
    }

    @PostMapping("/warehouse-stock/add")
    public String addStock(@RequestParam Long warehouseId,
                           @RequestParam Long productId,
                           @RequestParam int quantity,
                           RedirectAttributes redirectAttributes) {

        WarehouseModel warehouse = warehouseService.findById(warehouseId);
        ProductModel product = productService.findById(productId);

        WarehouseStockModel stock = new WarehouseStockModel();
        stock.setWarehouse(warehouse);
        stock.setProduct(product);
        stock.setQuantity(quantity);

        warehouseStockService.save(stock);
        redirectAttributes.addFlashAttribute("successMessage", "Запас успешно добавлен!");
        return "redirect:/warehouse-stock";
    }

    @PostMapping("/warehouse-stock/update")
    public String updateStock(@RequestParam Long id,
                              @RequestParam Long warehouseId,
                              @RequestParam Long productId,
                              @RequestParam int quantity,
                              RedirectAttributes redirectAttributes) {

        WarehouseModel warehouse = warehouseService.findById(warehouseId);
        ProductModel product = productService.findById(productId);

        WarehouseStockModel stock = warehouseStockService.findById(id);
        stock.setWarehouse(warehouse);
        stock.setProduct(product);
        stock.setQuantity(quantity);

        warehouseStockService.save(stock);
        redirectAttributes.addFlashAttribute("successMessage", "Запас успешно обновлен!");
        return "redirect:/warehouse-stock";
    }

    @PostMapping("/warehouse-stock/delete")
    public String deleteStock(@RequestParam Long id, RedirectAttributes redirectAttributes) {
        warehouseStockService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Запас успешно удален!");
        return "redirect:/warehouse-stock";
    }
}