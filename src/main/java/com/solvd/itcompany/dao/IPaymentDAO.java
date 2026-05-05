package com.solvd.itcompany.dao;

import com.solvd.itcompany.models.Payment;

public interface IPaymentDAO extends IBaseDAO<Payment> {

    Payment findByOrderId(Long orderId);
}
