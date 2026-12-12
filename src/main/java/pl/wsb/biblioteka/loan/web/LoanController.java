package pl.wsb.biblioteka.loan.web;

import org.springframework.web.bind.annotation.*;
import pl.wsb.biblioteka.loan.application.LoanService;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }
}