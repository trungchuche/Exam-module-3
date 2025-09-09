package org.example.exammodule3.service;

import org.example.exammodule3.DAO.VanPhongRepository;
import org.example.exammodule3.model.VanPhong;

import java.util.Collections;
import java.util.List;

public class VanPhongServiceImpl implements VanPhongService {
    private VanPhongRepository repository = new VanPhongRepository();
    @Override
    public List<VanPhong> findAll() {
        return repository.findAll();
    }

    @Override
    public void save(VanPhong vp) {
        repository.save(vp);
    }

    @Override
    public void delete(String maMB) {
        repository.delete(maMB);
    }

    @Override
    public List<VanPhong> search(String loaiVanPhong, Double gia, Integer tang) {
        return repository.search(loaiVanPhong, gia, tang);
    }
}
