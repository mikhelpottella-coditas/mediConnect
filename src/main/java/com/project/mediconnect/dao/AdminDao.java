package com.project.mediconnect.dao;

import com.project.mediconnect.entity.Admin;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminDao extends CrudRepository<Admin, Long> {
}
