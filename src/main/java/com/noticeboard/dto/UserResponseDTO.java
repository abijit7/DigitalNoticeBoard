package com.noticeboard.dto;
import lombok.Data;
import lombok.AllArgsConstructor;
@Data @AllArgsConstructor
public class UserResponseDTO { private Long id; private String email; private String role; }