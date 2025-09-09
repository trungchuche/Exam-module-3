package org.example.exammodule3.service;

import org.example.exammodule3.model.VanPhong;

import java.util.List;

public interface VanPhongService {
    List<VanPhong> findAll();
    void save(VanPhong vp);
    void delete(String maMB);
    List<VanPhong> search(String loaiVanPhong, Double gia, Integer tang);

}
