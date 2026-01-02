package com.permission.example.service;

import com.permission.example.config.jwt.JwtService;
import com.permission.example.dto.Response.HttpResponse;
import com.permission.example.dto.User.UserDTO;
import com.permission.example.dto.Response.DataResponse;
import com.permission.example.dto.Response.ListResponse;
import com.permission.example.dto.Response.MessageResponse;
import com.permission.example.entity.Role;
import com.permission.example.entity.User;
import com.permission.example.exception.DuplicateEntryException;
import com.permission.example.exception.ResourceIncorrectException;
import com.permission.example.exception.ResourceNotFoundException;
import com.permission.example.repository.RoleRepository;
import com.permission.example.repository.UserRepository;
import com.permission.example.service.Impl.UserService;
import com.permission.example.util.AppUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class userServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JwtService jwtService;
    private final AppUtil appUtil;
    private final PasswordEncoder passwordEncoder;

    public userServiceImpl(UserRepository userRepository, RoleRepository roleRepository, JwtService jwtService, AppUtil appUtil, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.jwtService = jwtService;
        this.appUtil = appUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public MessageResponse addUser(UserDTO userDTO){
        if(userRepository.existsByEmail(userDTO.getEmail())){
            throw new DuplicateEntryException("User already exists !");
        }

        if(userRepository.existsByMobileNo("+91-"+userDTO.getPhoneNumber())){
            throw new DuplicateEntryException("Mobile number already exists !");
        }

        Role role = new Role();
        if(userDTO.getRoleId() != null){
            role = roleRepository.findById(userDTO.getRoleId())
                    .orElseThrow(()-> new ResourceNotFoundException("Role not found !"));
        }
        else{
            role = roleRepository.findById(2)
                    .orElseThrow(()-> new ResourceNotFoundException("Role not found !"));
        }

        User user = new User();
        user.setFullName(userDTO.getFullName());
        user.setEmail(userDTO.getEmail());
        user.setIs_deleted(false);
        user.setRole(role);
        user.setMobileNo("+91-"+userDTO.getPhoneNumber());
        user.setAuthToken(jwtService.generateToken(userDTO.getEmail()));
        user.setUpdatedAt(null);
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setPwd(userDTO.getPassword());
        user.setCreatedAt(LocalDate.now());
        user.setUpdatedAt(null);
        userRepository.save(user);

        return new MessageResponse(true, HttpStatus.OK,"user added successfully");
    }

    @Override
    public DataResponse getByUserId(Integer userId){
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("User not found !"));

        if(user.getIs_deleted()){
            throw new ResourceIncorrectException("User deleted !");
        }

        return new DataResponse(true,HttpStatus.OK,appUtil.EntityToUserDTO(user));
    }

    @Override
    public ListResponse getAllUser(){
        List<User> userList = new ArrayList<>();
        for(User user : userRepository.findAll()){
            if(!user.getIs_deleted()) {
                userList.add(user);
            }
        }

        if(userList.isEmpty()){
            throw new ResourceNotFoundException("User not found !");
        }
        return new ListResponse(true,HttpStatus.OK,appUtil.EntityToListListUserDTO(userList));
    }

    @Override
    public MessageResponse update(UserDTO userDTO){
        User user = userRepository.findById(userDTO.getUserId())
                .orElseThrow(()-> new ResourceNotFoundException("User not found !"));

        if(userRepository.existsByEmail(userDTO.getEmail())){
            throw new DuplicateEntryException("User already exists !");
        }

        if(userRepository.existsByMobileNo("+91-"+userDTO.getPhoneNumber())){
            throw new DuplicateEntryException("Mobile number already exists !");
        }

        if(userDTO.getEmail() != null && !userDTO.getEmail().isEmpty()){
            user.setEmail(userDTO.getEmail());
        }
        if(userDTO.getFullName() != null && !userDTO.getFullName().isEmpty()){
            user.setFullName(userDTO.getFullName());
        }
        if(userDTO.getPhoneNumber() != null && !userDTO.getPhoneNumber().isEmpty()){
            user.setMobileNo(userDTO.getPhoneNumber());
        }

        user.setUpdatedAt(LocalDate.now());
        userRepository.save(user);
        return new MessageResponse(true,HttpStatus.OK,"User updated successfully");
    }

    @Override
    public MessageResponse softDelete(Integer userId){
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("User not found !"));

        if(user.getIs_deleted()){
            throw new DuplicateEntryException("User already deleted !");
        }

        user.setIs_deleted(true);
        userRepository.save(user);
        return new MessageResponse(true,HttpStatus.OK,"User deleted successfully");
    }

    @Override
    public ListResponse deleted() {

        List<User> userList = new ArrayList<>();
        for(User user : userRepository.findAll()){
            if(user.getIs_deleted()) {
                userList.add(user);
            }
        }

        if(userList.isEmpty()){
            throw new ResourceNotFoundException("User not found !");
        }
        return new ListResponse(true,HttpStatus.OK,appUtil.EntityToListListUserDTO(userList));
    }

    @Override
    public MessageResponse restore(Integer userId){
        User user = userRepository.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("User not found !"));

        if(!user.getIs_deleted()){
            throw new DuplicateEntryException("User not deleted !");
        }

        user.setIs_deleted(false);
        userRepository.save(user);
        return new MessageResponse(true,HttpStatus.OK,"User restore successfully");
    }

    @PersistenceContext
    private EntityManager entityManager;

    public HttpResponse getAllUsersResponse(
            int page,
            int size,
            String sortBy,
            String sortDir,
            String search,
            boolean isDeleted,
            boolean isActive
    ) {
        try {
            Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

            CriteriaBuilder cb = entityManager.getCriteriaBuilder();

            CriteriaQuery<User> query = cb.createQuery(User.class);
            Root<User> root = query.from(User.class);

            // Predicates
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.equal(root.get("isDeleted"), isDeleted));
            predicates.add(cb.equal(root.get("isActive"), isActive));

            if (search != null && !search.trim().isEmpty()) {
                String pattern = "%" + search.toLowerCase() + "%";
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("email")), pattern),
                        cb.like(cb.lower(root.get("fullName")), pattern),
                        cb.like(cb.lower(root.get("phoneNumber")), pattern)
                ));
            }

            query.where(predicates.toArray(new Predicate[0]));
            if (sortBy != null && !sortBy.isEmpty()) {
                List<Order> orders = new ArrayList<>();
                Path<?> sortPath = root.get(sortBy);
                if ("desc".equalsIgnoreCase(sortDir)) {
                    orders.add(cb.desc(sortPath));
                } else {
                    orders.add(cb.asc(sortPath));
                }
                query.orderBy(orders);
            } else {
                // Default sort by userId ascending
                query.orderBy(cb.asc(root.get("userId")));
            }


            TypedQuery<User> typedQuery = entityManager.createQuery(query);
            typedQuery.setFirstResult(page * size);
            typedQuery.setMaxResults(size);
            List<User> users = typedQuery.getResultList();

            Integer totalElements = users.size();

            // Map users to DTOs with normal for-loop
            List<UserDTO> userDTOs = new ArrayList<>();
            for (User user : users) {
                UserDTO dto = new UserDTO();
                dto.setUserId(user.getUserId());
                dto.setEmail(user.getEmail());
                dto.setPhoneNumber(user.getMobileNo());
                dto.setFullName(user.getFullName());
                dto.setPassword(null);
                dto.setRoleId(null);
                userDTOs.add(dto);
            }

            int totalPages = (int) Math.ceil((double) totalElements / size);
            boolean last = page >= totalPages - 1;

            HttpResponse response = new HttpResponse();
            response.setSuccess(true);
            response.setSuccessCode(HttpStatus.OK);
            response.setPageNumber(page);
            response.setPageSize(size);
            response.setTotalElements(totalElements.intValue());
            response.setTotalPages(totalPages);
            response.setLast(last);
            response.setData(userDTOs);

            return response;

        } catch (Exception ex) {
            throw new ResourceNotFoundException("Failed to fetch users: " + ex.getMessage());
        }
    }
}
