package com.noticeboard.service;
import com.noticeboard.dto.NoticeDTO;
import com.noticeboard.model.Notice;
import com.noticeboard.repository.NoticeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NoticeService {
    @Autowired private NoticeRepository noticeRepo;

    private NoticeDTO convertToDTO(Notice n) {
        NoticeDTO dto = new NoticeDTO();
        dto.setId(n.getId());
        dto.setTitle(n.getTitle());
        dto.setContent(n.getContent());
        dto.setCategory(n.getCategory());
        dto.setPostedDate(n.getPostedDate());
        return dto;
    }

    private Notice convertToEntity(NoticeDTO dto) {
        Notice n = new Notice();
        n.setTitle(dto.getTitle());
        n.setContent(dto.getContent());
        n.setCategory(dto.getCategory());
        return n;
    }

    public List<NoticeDTO> getAll() {
        return noticeRepo.findAllByOrderByPostedDateDesc().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<NoticeDTO> getByCategory(String cat) {
        if(cat.equalsIgnoreCase("All")) return getAll();
        return noticeRepo.findByCategory(cat).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public NoticeDTO createNotice(NoticeDTO dto) {
        Notice saved = noticeRepo.save(convertToEntity(dto));
        return convertToDTO(saved);
    }
    public void deleteNotice(Long id) { noticeRepo.deleteById(id); }
    public  NoticeDTO updateNotice (Long id, NoticeDTO noticeDTO){
        Notice existNotice = noticeRepo.findById(id).orElseThrow(()-> new RuntimeException());
        existNotice.setTitle(noticeDTO.getTitle());
        existNotice.setContent(noticeDTO.getContent());
        existNotice.setCategory(noticeDTO.getCategory());
        Notice updatedNotice = noticeRepo.save(existNotice);
        return convertToDTO(updatedNotice);

    }
}