package com.noticeboard.controller;
import com.noticeboard.dto.*;
import com.noticeboard.model.Notice;
import com.noticeboard.service.NoticeService;
import com.noticeboard.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class MainController {

    @Autowired private UserService userService;
    @Autowired private NoticeService noticeService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterDTO dto) {
        UserResponseDTO response = userService.register(dto);
        if(response == null) return ResponseEntity.badRequest().body("Email exists");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dto) {
        UserResponseDTO response = userService.login(dto);
        if(response == null) return ResponseEntity.status(401).body("Invalid Creds");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/notices")
    public List<NoticeDTO> getAll() { return noticeService.getAll(); }
    @GetMapping("/notices/{cat}")
    public List<NoticeDTO> getByCat(@PathVariable String cat) { return noticeService.getByCategory(cat); }
    @PostMapping("/notices")
    public NoticeDTO add(@RequestBody NoticeDTO dto) { return noticeService.createNotice(dto); }
    @DeleteMapping("/notices/{id}")
    public void delete(@PathVariable Long id) { noticeService.deleteNotice(id); }
    @PutMapping("/notices/{id}")
    public NoticeDTO update(@PathVariable Long id,@RequestBody NoticeDTO noteDTO){

NoticeDTO updatedNotice = noticeService.updateNotice(id,noteDTO);
return updatedNotice;
    }
}