package com.noticeboard.dto;
import lombok.Data;
import java.time.LocalDate;
@Data
public class NoticeDTO {
    private Long id;
    private String title;
    private String content;
    private String category;
    private LocalDate postedDate;
}