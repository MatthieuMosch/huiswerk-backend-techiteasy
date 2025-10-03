//in teams-class (les 11) Robert-Jan made a "controller" package (singular)
//the exercise tells me to make a "controllers" package (plural)
//what is the most used convention? plural (controllers/exceptions/models/..) or singular?

package nl.novi.matthieu.techiteasy.controllers;

import nl.novi.matthieu.techiteasy.models.Television;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/televisions") //main path
public class TelevisionController {

    //fake database
    Map<Integer, Television> TelevisionMap = new HashMap<Integer, Television>();

    //endpoint to add a television to the hashmap
    //the television attributes have to be send in the body of the message (sent via postman)
    @PostMapping
    public ResponseEntity<Television> createTelevision(@RequestBody Television television) {
        this.TelevisionMap.put(television.getId(), television);
        return new ResponseEntity<>(television, HttpStatus.CREATED); //status 201
    }

    //endpoint to get all televisions from the hashmap
    //a hashmap with television objects with all attributes will be returned (view in postman)
    @GetMapping
    public ResponseEntity<Map<Integer, Television>> getAllTelevisions() {
        return new ResponseEntity<>(this.TelevisionMap, HttpStatus.OK); //status 200
    }

}
