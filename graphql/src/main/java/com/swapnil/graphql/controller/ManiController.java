package com.swapnil.graphql.controller;

import com.swapnil.graphql.domain.Mani;
import com.swapnil.graphql.service.ManiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ManiController {

    private final ManiService maniService;

    ManiController(ManiService maniService) {
        this.maniService = maniService;
    }

    @GetMapping("/manies")
    public List<Mani> getAll() {
        return maniService.getAllManies();
    }


}
