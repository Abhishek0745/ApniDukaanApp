package in.scalive.ApniDukaan.service.impl;


import java.util.List;

import in.scalive.ApniDukaan.dto.request.UpdateUserRequestDTO;
import in.scalive.ApniDukaan.dto.request.UserRequestDTO;
import in.scalive.ApniDukaan.dto.response.UserResponseDTO;

public interface UserService {
      UserResponseDTO createUser(UserRequestDTO userRequest);
      UserResponseDTO getUserById(Long id);
      UserResponseDTO getUserByEmail(String email);
      List<UserResponseDTO> getAllUsers();
      List<UserResponseDTO> getActiverUsers();
      UserResponseDTO updateUser(Long id, UpdateUserRequestDTO userRequest);
      void activateUser(Long id);
      void deActivateUser(Long id);
      List<UserResponseDTO> searchUser(String keyword);
      boolean existsByEmail(String email);
}

