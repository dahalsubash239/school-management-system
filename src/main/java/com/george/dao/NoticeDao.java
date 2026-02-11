package com.george.dao;

import com.george.model.Admin;
import com.george.model.Notice;

import java.util.ArrayList;

public interface NoticeDao {
    public boolean save(Notice notice);

    public ArrayList<Notice> findAll();

    public Notice getByTitle(String title);

    public int count();
}
