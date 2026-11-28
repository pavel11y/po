package org.example.pc.service;
import org.example.pc.model.DiscountModel;
import org.example.pc.model.ProductModel;
import org.example.pc.repository.DiscountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DiscountServiceImpl implements DiscountService {

    @Autowired
    private DiscountRepository discountRepository;

    @Override
    public Page<DiscountModel> findAll(Pageable pageable) {
        return discountRepository.findAll(pageable);
    }

    @Override
    public DiscountModel findById(Long id) {
        return discountRepository.findById(id).orElse(null);
    }

    @Override
    public DiscountModel save(DiscountModel discount) {
        return discountRepository.save(discount);
    }

    @Override
    public void deleteById(Long id) {
        discountRepository.deleteById(id);
    }

    @Override
    public Page<DiscountModel> searchByName(String name, Pageable pageable) {
        if (name == null || name.isEmpty()) {
            return discountRepository.findAll(pageable);
        }
        return discountRepository.findByNameContainingIgnoreCase(name, pageable);
    }

    @Override
    public Page<DiscountModel> findByProduct(ProductModel product, Pageable pageable) {
        return discountRepository.findByProduct(product, pageable);
    }

    @Override
    public long getTotalCount() {
        return discountRepository.count();
    }
}