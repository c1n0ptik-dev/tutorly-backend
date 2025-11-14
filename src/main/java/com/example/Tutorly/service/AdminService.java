package com.example.Tutorly.service;

import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.Tutorly.dto.TutorDTO;
import com.example.Tutorly.dto.TutorPageDTO;
import com.example.Tutorly.dto.TutorStatusCountDTO;
import com.example.Tutorly.dto.request.AdminFilter;
import com.example.Tutorly.enums.TutorStatus;
import com.example.Tutorly.exception.UserNotFoundException;
import com.example.Tutorly.model.Tutor;
import com.example.Tutorly.repository.interfaces.ITutorRepository;
import com.example.Tutorly.repository.interfaces.IUserRepository;
import com.example.Tutorly.service.interfaces.IAdminService;
import com.example.Tutorly.service.mapper.TutorMapper;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AdminService implements IAdminService {
    private final IUserRepository userRepository;
    private final ITutorRepository tutorRepository;
    private final TutorMapper tutorMapper;

    @Override
    public TutorStatusCountDTO getAdminDashboardData() {
        Map<String, Integer> data = userRepository.getAdminDashboardData();
        return TutorStatusCountDTO.builder().totalTutors(data.get("totalTutors"))
                .pendingTutors(data.get("pendingTutors")).verifiedTutors(data.get("verifiedTutors")).build();
    }

    @Override
    public TutorPageDTO getTutorsPerPage(Pageable pageable, AdminFilter filter) {
        Page<TutorDTO> tutors = tutorRepository.getTutorsPerPage(pageable, filter).map(tutorMapper::toTutorDTO);


        TutorPageDTO response = TutorPageDTO.builder().tutors(tutors.getContent()).currentPage(pageable.getPageNumber())
                .totalElements(tutors.getTotalElements()).totalPages(tutors.getTotalPages()).hasNext(tutors.hasNext())
                .hasPrevious(tutors.hasPrevious()).build();

        return response;
    }

    @Override 
    public TutorDTO updateTutorStatus(Long id, String statusString){
        TutorStatus status = TutorStatus.valueOf(statusString);

        Tutor tutor = tutorRepository.findById(id).orElseThrow(() -> new UserNotFoundException("Tutor not found: " + id));

        if (tutor.getAccountStatus() == status){
            throw new IllegalArgumentException("Tutor already has status: " + id);
        }

        if (status == TutorStatus.VERIFIED && tutor.getCertificationUrl().equals(null)){
            throw new IllegalArgumentException("Tutor without document cannot be verified.");
        }

        tutor.setAccountStatus(status);
        tutorRepository.save(tutor);

        return tutorMapper.toTutorDTO(tutor);
    }
}
