package com.monish.user.service.impl;

import com.monish.user.service.entities.Hotel;
import com.monish.user.service.entities.Rating;
import com.monish.user.service.entities.User;
import com.monish.user.service.exceptons.ResourceNotFoundException;
import com.monish.user.service.external.services.HotelService;
import com.monish.user.service.repositories.userRepository;
import com.monish.user.service.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class userService implements UserService {

    @Autowired
    private userRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;

    private Logger logger = LoggerFactory.getLogger(userService.class);

    @Override
    public User saveUser(User user){
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User with given ID not found on server ::" + userId));
        Rating[] ratingsOfUser = restTemplate.getForObject("http://RATING-SERVICE/ratings/users/" + user.getUserId(), Rating[].class);
        logger.info("{}",ratingsOfUser);

       List<Rating> ratings = Arrays.stream(ratingsOfUser).toList();

        List<Rating> ratingList = ratings.stream().map(rating -> {
          //  ResponseEntity<Hotel> forEntity= restTemplate.getForEntity("http://HOTEL-SERVICE/ratings/users/"+ rating.getHotelId(), Hotel.class);
            Hotel hotel = hotelService.getHotel(rating.getHotelId());
       //     logger.info("response status code : ",forEntity.getStatusCode());
            return rating;
        }).collect(Collectors.toList());

        user.setRatings(ratings);
        return user;
    }
}
