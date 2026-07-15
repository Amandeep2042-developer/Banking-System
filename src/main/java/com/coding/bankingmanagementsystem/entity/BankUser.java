package com.coding.bankingmanagementsystem.entity;


import com.coding.bankingmanagementsystem.Enum.PermissionType;
import com.coding.bankingmanagementsystem.Enum.RolePermissionMapping;
import com.coding.bankingmanagementsystem.Enum.RoleType;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;
import java.util.stream.Collectors;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BankUser implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private Set<RoleType> roles ;


    private boolean enabled;

    @Enumerated(EnumType.STRING)
 private PermissionType permissionType ;

    @OneToOne(mappedBy = "bankUser",
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER)
    private Customer customer;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
         roles.forEach(  roleType -> {
             Set<SimpleGrantedAuthority> permission = RolePermissionMapping.getAuthoritiesForRole(roleType) ;
             authorities.addAll(permission);
             authorities.add(new SimpleGrantedAuthority("ROLE_"+roleType.name()));
         } );

        return authorities ;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }
}
