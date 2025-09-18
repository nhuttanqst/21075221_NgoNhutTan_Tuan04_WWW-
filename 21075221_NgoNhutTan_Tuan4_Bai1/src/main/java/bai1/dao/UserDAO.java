package bai1.dao;

import bai1.models.User;

public interface UserDAO {
	public User add(User user);
	public boolean isEmailExists(String email);
}