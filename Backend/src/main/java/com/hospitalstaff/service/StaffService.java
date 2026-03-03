package com.hospitalstaff.service;

import java.util.List;
import com.hospitalstaff.dto.*;

public interface StaffService {

    StaffResponseDTO createStaff(StaffRequestDTO request);

    List<StaffResponseDTO> getAllStaff();

    void deleteStaff(Long id);
}