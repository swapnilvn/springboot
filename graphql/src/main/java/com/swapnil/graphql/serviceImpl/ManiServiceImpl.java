package com.swapnil.graphql.serviceImpl;

import com.swapnil.graphql.domain.Mani;
import com.swapnil.graphql.service.ManiService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManiServiceImpl implements ManiService {
    @Override
    public List<Mani> getAllManies() {


        return List.of();
    }
}
