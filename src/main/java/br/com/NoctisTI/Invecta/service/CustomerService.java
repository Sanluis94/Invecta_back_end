package br.com.NoctisTI.Invecta.service;

import br.com.NoctisTI.Invecta.dto.CustomerDTO;
import br.com.NoctisTI.Invecta.entity.Customer;
import br.com.NoctisTI.Invecta.mapper.CustomerMapper;
import br.com.NoctisTI.Invecta.repository.SQL.CustomerSQLRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerSQLRepository customerRepository;

    @Autowired
    private CustomerMapper customerMapper;

    public List<CustomerDTO> findAll() {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream().map(customerMapper::toDTO).toList();
    }

    public Optional<CustomerDTO> findById(Long id) {
        return customerRepository.findById(id).map(customerMapper::toDTO);
    }

    public CustomerDTO create(CustomerDTO dto) {
        Customer customer = customerMapper.toEntity(dto);
        return customerMapper.toDTO(customerRepository.save(customer));
    }

    public CustomerDTO update(Long id, CustomerDTO dto) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());
        return customerMapper.toDTO(customerRepository.save(customer));
    }

    public void delete(Long id) {
        customerRepository.deleteById(id);
    }
}