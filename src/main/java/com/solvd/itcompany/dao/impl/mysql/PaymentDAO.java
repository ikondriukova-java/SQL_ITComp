package com.solvd.itcompany.dao.impl.mysql;

import com.solvd.itcompany.dao.IPaymentDAO;
import com.solvd.itcompany.models.Payment;
import com.solvd.itcompany.util.AbstractMySQLDB;

import java.util.List;

public class PaymentDAO extends AbstractMySQLDB implements IPaymentDAO {

    @Override
    public void save(Payment entity) {
        // TODO: implement
    }

    @Override
    public void update(Payment entity) {
        // TODO: implement
    }

    @Override
    public Payment getById(Long id) {
        // TODO: implement
        return null;
    }

    @Override
    public void deleteById(Long id) {
        // TODO: implement
    }

    @Override
    public List<Payment> getAll() {
        // TODO: implement
        return List.of();
    }

    @Override
    public Payment findByOrderId(Long orderId) {
        // TODO: implement
        return null;
    }
}
