package com.amo.details.controller;

import com.amo.commons.vo.LivegoodsResult;
import com.amo.details.service.DetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DetailsController {
    @Autowired
    private DetailsService detailsService;

    @GetMapping("/details")
    public LivegoodsResult details(Long id){
        return detailsService.showHouseDetails(id);
    }
}
