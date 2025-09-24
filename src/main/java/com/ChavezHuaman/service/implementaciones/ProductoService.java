package com.ChavezHuaman.service.implementaciones;

import com.ChavezHuaman.model.Producto;
import com.ChavezHuaman.repository.IGenericRepository;
import com.ChavezHuaman.repository.IProductoRepository;
import com.ChavezHuaman.service.IProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductoService extends GenericService<Producto, Integer> implements IProductoService {
    private final IProductoRepository repo;
    @Override
    protected IGenericRepository<Producto, Integer> getRepo() {
        return repo;
    }
}
