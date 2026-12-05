
package com.hospital.service;

import com.hospital.model.Bill;
import com.hospital.repository.BillRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {

    private final BillRepository billRepository;

    public BillService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    public Bill saveBill(Bill bill) {

        double total =
                bill.getConsultationFee()
                + bill.getMedicineFee()
                + bill.getOtherCharges();

        bill.setTotalAmount(total);

        if (bill.getPaymentStatus() == null
                || bill.getPaymentStatus().isBlank()) {
            bill.setPaymentStatus("PENDING");
        }

        return billRepository.save(bill);
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Optional<Bill> getBillById(Long id) {
        return billRepository.findById(id);
    }

    public void deleteBill(Long id) {
        billRepository.deleteById(id);
    }
}
