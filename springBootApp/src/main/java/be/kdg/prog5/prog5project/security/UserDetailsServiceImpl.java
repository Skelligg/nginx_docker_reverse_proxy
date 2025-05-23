package be.kdg.prog5.prog5project.security;

import be.kdg.prog5.prog5project.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmailIgnoreCase(username)
                .map(user -> new UserDetailsImpl(user.getEmail(), user.getPassword(),
                        List.of(new SimpleGrantedAuthority(user.getRole().toString())),
                        user.getId()))
                .orElseThrow(() -> new UsernameNotFoundException(username));
    }

}
