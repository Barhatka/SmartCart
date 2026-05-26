package ru.student.smartcart.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.student.smartcart.dto.CreatePaymentRequest;
import ru.student.smartcart.entity.Order;
import ru.student.smartcart.entity.Payment;
import ru.student.smartcart.model.OrderStatus;
import ru.student.smartcart.model.PaymentStatus;
import ru.student.smartcart.repository.PaymentRepository;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final OrderService orderService;

    @Transactional
    public Payment pay(String username, boolean admin, CreatePaymentRequest request) {
        Order order = orderService.findByIdForUser(request.orderId(), username, admin);
        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setAmount(order.getTotalPrice());
        payment.setPaymentMethod(request.paymentMethod());
        payment.setPaymentStatus(PaymentStatus.PAID);
        orderService.updateStatus(order.getId(), OrderStatus.PAID);
        return paymentRepository.save(payment);
    }
}
