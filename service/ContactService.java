package com.example.finalshop.service;

import org.springframework.stereotype.Service;

import com.example.finalshop.dto.ContactRequestDTO;
import com.example.finalshop.entity.ContactMessageEntity;
import com.example.finalshop.repository.ContactRepository;

@Service
public class ContactService {

    private final ContactRepository contactRepo;

    public ContactService(ContactRepository contactRepo) {
        this.contactRepo = contactRepo;
    }

    public ContactMessageEntity saveMessage(ContactRequestDTO req) {

        ContactMessageEntity msg = new ContactMessageEntity();
        msg.setName(req.getName());
        msg.setEmail(req.getEmail());
        msg.setMessage(req.getMessage());

        return contactRepo.save(msg);
    }
}
