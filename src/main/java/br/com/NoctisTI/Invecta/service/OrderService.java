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
import br.com.NoctisTI.Invecta.repository.SQL.ProductSQLRepository;
import br.com.NoctisTI.Invecta.exception.ResourceNotFoundException;
import org.springframework.transaction.annotation.Transactional;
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
    private ProductSQLRepository productRepository;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private OrderItemMapper orderItemMapper;

    @Transactional(readOnly = true)
    public List<OrderDTO> findAll() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream().map(orderMapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public Optional<OrderDTO> findById(Long id) {
        return orderRepository.findById(id).map(orderMapper::toDTO);
    }

    @Transactional
    public OrderDTO create(OrderDTO dto) {
        Order order = new Order();
        order.setOrderDate(dto.getOrderDate());

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
        order.setCustomer(customer);

        List<OrderItem> items = dto.getItems().stream()
                .map(itemDto -> attachProduct(order, itemDto))
                .collect(Collectors.toList());

        order.setItems(items);
        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDTO(savedOrder);
    }

    @Transactional
    public OrderDTO update(Long id, OrderDTO dto) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado"));

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
        order.setCustomer(customer);
        order.setOrderDate(dto.getOrderDate());

        List<OrderItem> updatedItems = dto.getItems().stream()
                .map(itemDto -> attachProduct(order, itemDto))
                .collect(Collectors.toList());

        order.getItems().clear();
        order.getItems().addAll(updatedItems);

        Order savedOrder = orderRepository.save(order);
        return orderMapper.toDTO(savedOrder);
    }

    private OrderItem attachProduct(Order order, OrderItemDTO dto) {
        var product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + dto.getProductId()));
        var item = orderItemMapper.toEntity(dto);
        item.setProduct(product);
        item.setOrder(order);
        return item;
    }

    public void delete(Long id) {
        orderRepository.deleteById(id);
    }
}
