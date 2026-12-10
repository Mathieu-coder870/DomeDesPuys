package fr.simplon.domedespuys.service.security;

import fr.simplon.domedespuys.config.jwt.JwtTokenUtil;
import fr.simplon.domedespuys.dto.JwtResponse;
import fr.simplon.domedespuys.dto.LoginDTO;
import fr.simplon.domedespuys.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class JwtAuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenUtil jwtService;

    public JwtResponse authenticate(LoginDTO dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.username(), dto.password()));

        User user = (User) authentication.getPrincipal();
        String token = jwtService.generateAccessToken(user);
        return new JwtResponse(token);
    }

}
