package br.com.NoctisTI.Invecta.service;

import br.com.NoctisTI.Invecta.dto.OrderDTO;
import br.com.NoctisTI.Invecta.dto.OrderItemDTO;
import br.com.NoctisTI.Invecta.entity.Customer;
import br.com.NoctisTI.Invecta.entity.Order;
import br.com.NoctisTI.Invecta.entity.OrderItem;
import br.com.NoctisTI.Invecta.mapper.OrderItemMapper;
import br.com.NoctisTI.Invecta.mapper.OrderMapper;
import br.com.NoctisTI.Invecta.repository.SQL.CustomerSQLRepository;
import br.com.NoctisTI.Invecta.repository.SQL.OrderSQLRepository;
import br.com.NoctisTI.Invecta.repository.SQL.OrderItemSQLRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private OrderSQLRepository orderRepository;

    @Autowired
    private CustomerSQLRepository customerRepository;

    @Autowired
    private OrderItemSQLRepository orderItemRepository;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private OrderItemMapper orderItemMapper;

    public List<OrderDTO> findAll() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream().map(orderMapper::toDTO).toList();
    }

    public Optional<OrderDTO> findById(Long id) {
        return orderRepository.findById(id).map(orderMapper::toDTO);
    }

    public OrderDTO create(OrderDTO dto) {
        Order order = orderMapper.toEntity(dto);

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        order.setCustomer(customer);

        List<OrderItem> items = dto.getItems().stream()
                .map(orderItemMapper::toEntity)
                .peek(item -> item.setOrder(order))
                .collect(Collectors.toList());

        order.setItems(items);
        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDTO(savedOrder);
    }

    public OrderDTO update(Long id, OrderDTO dto) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        order.setCustomer(customer);
        order.setOrderDate(dto.getOrderDate());

        List<OrderItem> updatedItems = dto.getItems().stream()
                .map(orderItemMapper::toEntity)
                .peek(item -> item.setOrder(order))
                .collect(Collectors.toList());

        order.getItems().clear();
        order.getItems().addAll(updatedItems);

        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDTO(savedOrder);
    }

    public void delete(Long id) {
        orderRepository.deleteById(id);
    }
}
