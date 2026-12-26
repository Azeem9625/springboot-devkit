package dev.toolkit;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")
public class DemoController {
 public record Greeting(@NotBlank String name) {}
 @GetMapping("/health") public ApiResponse<String> health(){return ApiResponse.ok("UP");}
 @PostMapping("/greet") public ApiResponse<String> greet(@Valid @RequestBody Greeting request){return ApiResponse.ok("Hello, "+request.name());}
}
