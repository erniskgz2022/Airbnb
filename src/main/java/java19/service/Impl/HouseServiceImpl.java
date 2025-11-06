package java19.service.Impl;

import java19.Entity.House;
import java19.service.GenericService;
import java19.service.HouseService;

import java.util.List;

public class HouseServiceImpl implements GenericService<House>,HouseService {
    @Override
    public void create(House house) {

    }

    @Override
    public List<House> getAll() {
        return List.of();
    }

    @Override
    public House findById(Long id) {
        return null;
    }

    @Override
    public void update(Long id, House house) {

    }

    @Override
    public void delete(Long id) {

    }
}
