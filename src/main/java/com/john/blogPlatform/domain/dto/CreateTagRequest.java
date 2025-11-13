package com.john.blogPlatform.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateTagRequest {
    @NotEmpty(message = "At least one tag name is required")
    @Size(max = 10, message = "max tags allowed {max}")
    Set<@NotBlank(message = "Tag must be between {min} and {max} characters")
    @Pattern(regexp = "^[\\w\\s-]+$", message = "Tag name can only contain letters numbers, spaces, and hyphens")
            String> tags;
}
