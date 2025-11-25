package com.base.demo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HostelService {

    private final HostelRepository hostelRepository;

    public HostelService(HostelRepository repository) {
        this.hostelRepository = repository;
    }

    public Hostel save(Hostel hostel){
       return hostelRepository.save(hostel);
    }

    public List<Hostel> getAll(){
        return hostelRepository.findAll();
    }

    public Hostel getById(Long id){
        return hostelRepository.findById(id).orElse(null);
    }

    public Hostel update(Long id, Hostel h){
        Hostel updateHostel = hostelRepository.findById(id).get();
        updateHostel.setHostelName(h.getHostelName());
        updateHostel.setHostelOwner(h.getHostelOwner());
        return hostelRepository.save(updateHostel);
    }

    public void delete(Long id){
        hostelRepository.deleteById(id);
    }
}
