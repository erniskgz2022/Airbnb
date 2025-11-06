package java19.service.Impl;

import java19.Entity.Owner;
import java19.service.GenericService;
import java19.service.OwnerService;

import java.util.List;

public class OwnerServiceImpl implements GenericService<Owner>, OwnerService {
    @Override
    public void create(Owner owner) {

    }

    @Override
    public List<Owner> getAll() {
        return List.of();
    }

    @Override
    public Owner findById(Long id) {
        return null;
    }

    @Override
    public void update(Long id, Owner owner) {

    }

    @Override
    public void delete(Long id) {

    }
}
