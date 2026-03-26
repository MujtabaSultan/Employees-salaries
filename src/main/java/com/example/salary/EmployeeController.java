package com.example.salary;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class EmployeeController {

    private CSVProcessor csvProcessor;
    public EmployeeController(CSVProcessor csvProcessor){
        this.csvProcessor=csvProcessor;
    }
    @PostMapping("/")
    public ResponseEntity<byte[]> getUpdatedList(MultipartFile file) throws Exception{

        byte[] updatedFile = csvProcessor.processCSV(file);


        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"updated.csv\"")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(updatedFile);
    }
}
