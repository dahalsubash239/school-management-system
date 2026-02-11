package com.george.dao;

import com.george.model.AdmissionRequest;

import java.util.ArrayList;

public interface AdmissionDao {
    public boolean save(AdmissionRequest admissionRequest);

    public void approveRequest(AdmissionRequest admissionRequest, String password, String houseName, String section);

    public ArrayList<AdmissionRequest> pendingRequest();

    public int countPending();
}
