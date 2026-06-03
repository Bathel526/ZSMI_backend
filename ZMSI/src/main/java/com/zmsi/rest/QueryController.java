package com.zmsi.rest;

import com.zmsi.dto.QueryTO;
import com.zmsi.persistence.entity.QueryEntity;
import com.zmsi.service.QueryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/queries")
@CrossOrigin(origins = "*")
public class QueryController {

    private final QueryService queryService;

    public QueryController(QueryService queryService) {
        this.queryService = queryService;
    }


    // cos tutaj nie gra do konca do pop:

    @PostMapping
    public ResponseEntity<QueryEntity> addQuery(@RequestBody QueryTO queryTO) {
        QueryEntity queryEntity = queryService.addQuery(queryTO);
        if (queryEntity == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(queryEntity, HttpStatus.CREATED);
    }
}