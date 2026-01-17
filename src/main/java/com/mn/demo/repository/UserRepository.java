package com.mn.demo.repository;

import com.mn.demo.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    public User save(User user);
}
