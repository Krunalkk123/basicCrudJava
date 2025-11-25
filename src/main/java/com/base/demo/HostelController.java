package com.base.demo;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hostel")
public class HostelController {

    private final HostelService hostelService;

    public HostelController(HostelService hostelService){
        this.hostelService = hostelService;
    }

    @PostMapping("/create")
    public Hostel save(@RequestBody Hostel hostel){
        return hostelService.save(hostel);
    }

    @GetMapping("/getAll")
    public List<Hostel> getAllHostels(Hostel hostel){
        return hostelService.getAll();
    }

    @PutMapping("/update/{id}")
    public Hostel updateHostel(@PathVariable Long id, @RequestBody Hostel hostel){
        return hostelService.update(id, hostel);
    }

    @DeleteMapping("/delete/{id}")
    public String deletHostel(@PathVariable Long id){
        hostelService.delete(id);
        return "Hostel Deleted Successfully";
    }


}
