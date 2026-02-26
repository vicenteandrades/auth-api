package br.com.security.infra.security;

import br.com.security.exception.ResponseNotFoundException;
import br.com.security.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthConfig implements UserDetailsService {

    private final UserRepository repository;

    public AuthConfig(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findUserByLogin(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario não cadastrado em nosso sistema"));
    }
}
