package com.example.mtg_deckbuilder.controllers;

import com.example.mtg_deckbuilder.model.LibraryFilters;
import com.example.mtg_deckbuilder.model.OwnedCard;
import com.example.mtg_deckbuilder.advice.Sanitize;
import com.example.mtg_deckbuilder.security.CustomUserDetails;
import com.example.mtg_deckbuilder.service.api.ComboService;
import com.example.mtg_deckbuilder.model.SortOptions;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CombosController {
    private final ComboService comboService;

    public CombosController(ComboService comboService) {
        this.comboService = comboService;
    }

    @GetMapping("/personal-library/combos")
    public String combos(Model model, @AuthenticationPrincipal CustomUserDetails user) {
        LibraryFilters filters = new LibraryFilters();

        model.addAttribute("sortOptions", SortOptions.values());
        model.addAttribute("ownedCard", new OwnedCard());
        model.addAttribute("filters", filters);
        model.addAttribute("locationOptions", comboService.getLocations(user));
        model.addAttribute("cardCombos", comboService.getCombos(user, filters));
        return "combos/combo-browser";
    }

    @GetMapping(path = "/personal-library/combos-list", headers = "hx-request=true")
    public  String getCombos(@ModelAttribute("personalLibraryFilters") @Sanitize LibraryFilters personalLibraryFilters, Model model, @AuthenticationPrincipal CustomUserDetails user) {

        var combosList = comboService.getCombos(user, personalLibraryFilters);
        var locations = comboService.getLocations(user);

        model.addAttribute("sortOptions", SortOptions.values())
                .addAttribute("ownedCard", new OwnedCard())
                .addAttribute("locationOptions", locations)
                .addAttribute("cardCombos", combosList )
                .addAttribute("filters", personalLibraryFilters);

        return "combos/combos :: combos-section";

    }

    @GetMapping("/personal-library/combos/detail")
    public String comboDetail(
            @RequestParam String location,
            @RequestParam String cards,
            @RequestParam String description,
            Model model,
            @AuthenticationPrincipal CustomUserDetails user
    ) throws Exception {
        var detail = comboService.getComboDetail(user, location, cards, description);
        if (detail.isEmpty()) {
            return "redirect:/personal-library/combos";
        }

        model.addAttribute("comboDetail", detail.get());
        return "combos/combo-detail";
    }

}
