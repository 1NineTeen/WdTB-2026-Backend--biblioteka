package pl.wsb.biblioteka.loan.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import pl.wsb.biblioteka.loan.application.LoanService;
import pl.wsb.biblioteka.loan.entity.LoanStatus;
import pl.wsb.biblioteka.loan.dto.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    @GetMapping
    public List<LoanResponseDTO> all() {
        return service.all();
    }

    @GetMapping("/search")
    public List<LoanSearchDTO> search(
            @RequestParam LoanStatus status) {
        return service.search(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanResponseDTO create(
            @Valid @RequestBody NewLoanRequestDTO request) {
        return service.create(request);
    }
    @GetMapping("/{id}")
    public LoanDetailsDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @PatchMapping("/{id}/return")
    public LoanResponseDTO returnLoan(
            @PathVariable Long id) {
        return service.returnLoan(id);
    }
}