package com.george.dao;
import com.george.model.Admin;

import java.util.List;

public interface AdminDao {
    public void save(Admin Admin);
    public Admin findById(int id);
    public boolean deleteById(int id);

}
