package uz.pdp.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import uz.pdp.mapper.AuthUserMapper;
import uz.pdp.model.AuthUser;
import uz.pdp.model.dto.AuthUserRegisterDto;
import uz.pdp.repository.AuthUserRepository;

import java.util.Collections;

@Service
public class AuthUserService implements UserDetailsService {

    private final AuthUserRepository repository;
    private final AuthUserMapper mapper;

    public AuthUserService(AuthUserRepository repository, AuthUserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AuthUser authUser = repository.findByUsername(username).orElseThrow(
                () -> new UsernameNotFoundException(username)
        );
        return new User(authUser.getUsername(), authUser.getPassword(), Collections.emptyList());
    }

    public void register(AuthUserRegisterDto dto) {
        AuthUser authUser = mapper.fromDto(dto);
        repository.save(authUser);
    }
}
