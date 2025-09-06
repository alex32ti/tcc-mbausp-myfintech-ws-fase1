package com.alex32ti.mfws.service;


import com.alex32ti.mfws.dto.AuthRequest;
import com.alex32ti.mfws.dto.AuthResponse;
import com.alex32ti.mfws.dto.RefreshTokenRequest;
import com.alex32ti.mfws.dto.UserDto;
import com.alex32ti.mfws.infra.exception.AuthenticationException;
import com.alex32ti.mfws.model.Client;
import com.alex32ti.mfws.model.Staff;
import com.alex32ti.mfws.model.User;
import com.alex32ti.mfws.model.User.UserType;
import com.alex32ti.mfws.repository.UserRepository;
import com.alex32ti.mfws.util.CpfValidator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private ClientService clientService;

    @Autowired
    private StaffService staffService;

    @Transactional
    public AuthResponse login(AuthRequest request) {

        String cleanLogin=request.getLogin();
        if (request.getUserType()==UserType.CLIENT) {
            // Valida o CPF
            if (!CpfValidator.isValid(request.getLogin())) {
                throw new AuthenticationException("CPF inválido");
            }

            // Remove formatação do CPF
            cleanLogin =CpfValidator.clean(request.getLogin());            
        }
        

        // Autentica o usuário
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        cleanLogin,
                        request.getPassword()
                )
        );

        // Busca o usuário
        User user = userRepository.findByLoginAndActiveTrue(cleanLogin)
                .orElseThrow(() -> new AuthenticationException("Usuário não encontrado ou inativo"));

        // Atualiza último login
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        // Gera o token
        String jwtToken = jwtService.generateToken(user);
        LocalDateTime expiresAt = LocalDateTime.now().plusSeconds(jwtService.getExpirationTime() / 1000);
        UserDto userDto = UserDto.fromEntity(user);
        if (user.getType()== User.UserType.CLIENT) {
           
            Optional<Client> opClient=clientService.findClient(user.getLogin());
            if(opClient.isPresent()) {
                userDto.setName(opClient.get().getName());
            } else {
                throw new AuthenticationException("Cliente não encontrado");
            }                            
        }
        if(user.getType()==UserType.STAFF){
            Optional<Staff> opStaff=staffService.findByEmail(user.getLogin());
            if(opStaff.isPresent()) {
                userDto.setName(opStaff.get().getName());
            } else {
                throw new AuthenticationException("Funcionário não encontrado");
            }

        }

        return AuthResponse.builder()
                .token(jwtToken)
                .user(userDto)
                .expiresAt(expiresAt.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                .build();
    }

    @Transactional
    public void logout(String token) {
        // Aqui você pode implementar uma blacklist de tokens se necessário
        // Para este exemplo, vamos apenas logar a ação
        System.out.println("User logged out with token: " + token.substring(0, 10) + "...");
    }

    public AuthResponse refreshToken(RefreshTokenRequest request) {
        final String userDocumentNumber = jwtService.extractUsername(request.getRefreshToken());

        if (userDocumentNumber != null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(userDocumentNumber);

            if (jwtService.isTokenValid(request.getRefreshToken(), userDetails)) {
                User user = userRepository.findByLogin(userDocumentNumber)
                        .orElseThrow(() -> new AuthenticationException("Usuário não encontrado"));

                String newToken = jwtService.generateToken(userDetails);
                LocalDateTime expiresAt = LocalDateTime.now().plusSeconds(jwtService.getExpirationTime() / 1000);

                return AuthResponse.builder()
                        .token(newToken)
                        .user(UserDto.fromEntity(user))
                        .expiresAt(expiresAt.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                        .build();
            }
        }

        throw new AuthenticationException("Token de refresh inválido");
    }

    @Transactional
    public User createUser(String login, String email, String password) {
        // Valida CPF
        if (!CpfValidator.isValid(login)) {
            throw new IllegalArgumentException("CPF inválido");
        }

        String cleanLogin = login.replaceAll("[^\\d]", "");

        // Verifica se já existe
        if (userRepository.existsByLogin(cleanLogin)) {
            throw new IllegalArgumentException("Login já cadastrado");
        }

        // Cria o usuário
        User user = new User();
        user.setLogin(login);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(User.UserRole.CLIENT);
        user.setActive(true);

        return userRepository.save(user);
    }
}

