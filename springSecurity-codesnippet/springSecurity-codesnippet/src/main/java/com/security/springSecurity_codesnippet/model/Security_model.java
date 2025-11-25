package com.security.springSecurity_codesnippet.model;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "user_security ")
@Data
public class Security_model implements UserDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(nullable = false)
	private String username;

	@Column(nullable = false)

	private String password;

	@Column(nullable = false)

	private boolean status;

	@Column(nullable = false)

	private long phoneno;

	//it will be stored in string in db that is the meaning of enumtype.string
	@Enumerated(EnumType.STRING)
	private Role role;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		Set<GrantedAuthority> setAuthortiy = new HashSet<GrantedAuthority>();
		setAuthortiy.add(new SimpleGrantedAuthority("ROLE_" + role.name()));

		Set<GrantedAuthority> permissions = role.getPermission().stream()
				.map((x) -> new SimpleGrantedAuthority(x.name())).collect(Collectors.toSet());
		setAuthortiy.addAll(permissions);
		return setAuthortiy;
	}

}
