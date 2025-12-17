package bd.edu.seu.library.service;

import bd.edu.seu.library.dto.VendorDTO;
import bd.edu.seu.library.model.Vendor;
import bd.edu.seu.library.repository.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VendorService {

    @Autowired
    private VendorRepository repository;

    public List<VendorDTO> getAllVendors() {
        return repository.findAll().stream().map(v -> {
            VendorDTO dto = new VendorDTO();
            dto.setId(v.getId());
            dto.setName(v.getName());
            dto.setContact(v.getContact());
            dto.setEmail(v.getEmail());
            dto.setAddress(v.getAddress());
            return dto;
        }).collect(Collectors.toList());
    }

    @Transactional
    public void saveVendor(VendorDTO dto) {
        Vendor vendor = new Vendor();
        if (dto.getId() != 0) {
            vendor = repository.findById(dto.getId()).orElse(new Vendor());
        }
        vendor.setName(dto.getName());
        vendor.setContact(dto.getContact());
        vendor.setEmail(dto.getEmail());
        vendor.setAddress(dto.getAddress());
        repository.save(vendor);
    }

    @Transactional
    public void deleteVendor(int id) {
        repository.deleteById(id);
    }
}