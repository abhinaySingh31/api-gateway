package com.project.user_service.service;
import com.project.user_service.dto.UserRequestDTO;
import com.project.user_service.dto.UserResponseDTO;
import com.project.user_service.model.User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {
    private final List<User> users = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    public UserResponseDTO createUser(UserRequestDTO requestTheDTO){
        User user = new User();
        user.setId(idGenerator.getAndIncrement());
        user.setFirstName(requestTheDTO.getFirstName());
        user.setLastName(requestTheDTO.getLastName());
        user.setEmail(requestTheDTO.getEmail());
        user.setPassword(requestTheDTO.getPassword());
        user.setPhoneNumber(requestTheDTO.getPhoneNumber());

        user.setRole("USER");
        user.setActive(true);

        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        users.add(user);

        UserResponseDTO responseDTO = new UserResponseDTO();

        responseDTO.setId(user.getId());
        responseDTO.setFirstName(user.getFirstName());
        responseDTO.setLastName(user.getLastName());
        responseDTO.setEmail(user.getEmail());
        responseDTO.setPhoneNumber(user.getPhoneNumber());
        responseDTO.setRole(user.getRole());
        responseDTO.setActive(user.getActive());

        return responseDTO;
    }

    //Get all the sers
    public List<UserResponseDTO> getALLUser(){
        List<UserResponseDTO> responseList = new ArrayList<>();
        for(User user : users){
            UserResponseDTO responseDTO = new UserResponseDTO();
            responseDTO.setId(user.getId());
            responseDTO.setFirstName(user.getFirstName());
            responseDTO.setLastName(user.getLastName());
            responseDTO.setEmail(user.getEmail());
            responseDTO.setPhoneNumber(user.getPhoneNumber());
            responseDTO.setRole(user.getRole());
            responseDTO.setActive(user.getActive());

            responseList.add(responseDTO);
        }
        return responseList;
    }

    //Get user By ID
    public UserResponseDTO getUserById(Long id){
        for (User user : users) {
            if (user.getId() == id) {
                UserResponseDTO responseDTO = new UserResponseDTO();
                responseDTO.setId(user.getId());
                responseDTO.setFirstName(user.getFirstName());
                responseDTO.setLastName(user.getLastName());
                responseDTO.setEmail(user.getEmail());
                responseDTO.setPhoneNumber(user.getPhoneNumber());
                responseDTO.setRole(user.getRole());
                responseDTO.setActive(user.getActive());

                return responseDTO;
            }
        }
        throw new RuntimeException("User not found with ID: " + id);
    }

    public UserResponseDTO updateUser(Long id, UserRequestDTO requestDTO) {

        for (User user : users) {

            if (user.getId() == id) {

                user.setFirstName(requestDTO.getFirstName());
                user.setLastName(requestDTO.getLastName());
                user.setEmail(requestDTO.getEmail());
                user.setPhoneNumber(requestDTO.getPhoneNumber());

                user.setUpdatedAt(LocalDateTime.now());

                UserResponseDTO responseDTO = new UserResponseDTO();

                responseDTO.setId(user.getId());
                responseDTO.setFirstName(user.getFirstName());
                responseDTO.setLastName(user.getLastName());
                responseDTO.setEmail(user.getEmail());
                responseDTO.setPhoneNumber(user.getPhoneNumber());
                responseDTO.setRole(user.getRole());
                responseDTO.setActive(user.getActive());

                return responseDTO;
            }
        }

        throw new RuntimeException("User not found with ID: " + id);
    }
    public void deleteUser(Long id) {
        boolean deleted = users.removeIf(user -> user.getId() == id);
        if (!deleted) {
            throw new RuntimeException("User not found with ID: " + id);
        }
    }
}

