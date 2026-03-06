//package com.iheb.gestion_universite;
//
//import com.iheb.gestion_universite.role.RoleEntity;
//import com.iheb.gestion_universite.role.RoleRepository;
//import com.iheb.gestion_universite.user.UserEntity;
//import com.iheb.gestion_universite.user.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.h2.engine.User;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//
//@Component
//@RequiredArgsConstructor
//public class test implements CommandLineRunner {
//    private final PasswordEncoder passwordEncoder;
//    private final UserRepository userRepository;
//    private final RoleRepository roleRepository;
//
//
//    @Override
//    public void run(String... args) throws Exception {
//
//        createRoleIfNotExists("ROLE_ADMIN");
//        createRoleIfNotExists("ROLE_STUDENT");
//        createRoleIfNotExists("ROLE_PARENT");
//        createRoleIfNotExists("ROLE_PROF");
//
//        UserEntity user = createUser("test@gmail.com", "123");
//        RoleEntity role5 = roleRepository.findByName("ROLE_ADMIN")
//                .orElseThrow(() -> new RuntimeException("Role Not Found"));
//        user.getRole()
//                .add(role5);
//        userRepository.save(user);
//    }
//
//
//
//
//
//
////    HELPERS
//    private void createRoleIfNotExists(String name) {
//        if (roleRepository.findByName(name)
//                .isEmpty()) {
//            RoleEntity role = new RoleEntity();
//            role.setName(name);
//            roleRepository.save(role);
//        }
//    }
//
//    private UserEntity createUser(String email, String password) {
//
//        UserEntity users = userRepository.findByEmail(email)
//                .orElseGet(() -> {
//                    UserEntity user = new UserEntity();
//                    user.setEmail(email);
//                    user.setPassword(passwordEncoder.encode(password));
//                    return  user;
//                });
//        return users;
//    }
//}
//
//
