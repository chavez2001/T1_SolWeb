package com.ChavezHuaman.service.implementaciones;

import com.ChavezHuaman.model.Proveedor;
import com.ChavezHuaman.repository.IGenericRepository;
import com.ChavezHuaman.repository.IProveedorRepository;
import com.ChavezHuaman.service.IProveedorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProveedorService  extends GenericService<Proveedor, Integer> implements IProveedorService{
    private final IProveedorRepository repo;
    @Override
    protected IGenericRepository<Proveedor, Integer> getRepo() {
        return repo;
    }
}
