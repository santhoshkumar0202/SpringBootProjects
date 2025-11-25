package com.security.springSecurity_codesnippet.model;

import java.util.Set;

public enum Role {
	Admin(Set.of(Permissions.read,Permissions.delete,Permissions.update,Permissions.write)), 
	User(Set.of(Permissions.read));

private final Set<Permissions> permission;

	public Set<Permissions> getPermission() {
	return permission;
}

	Role(Set<Permissions> permission) {

		this.permission = permission;
	}
	
	

}
