package com.payment;

import org.hibernate.Session;
import org.hibernate.Transaction;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.List;

public class Test {

    public static void main(String[] args) {

        Session session = HBUtil.getSessionFactory().openSession();

        Transaction tr = session.beginTransaction();

        CreditCardPayment c = new CreditCardPayment(2000,"2026-03-06","12345678","Visa");
        UpiPayment u = new UpiPayment(500,"2026-03-06","vishal@upi");
        NetBankingPayment n = new NetBankingPayment(1500,"2026-03-06","SBI");

        session.persist(c);
        session.persist(u);
        session.persist(n);

        tr.commit();

        

        System.out.println("Payments Inserted Successfully");
        
        CriteriaBuilder cb = session.getCriteriaBuilder();

        CriteriaQuery<Payment> cq = cb.createQuery(Payment.class);

        Root<Payment> root = cq.from(Payment.class);

        cq.select(root).where(
                cb.between(root.get("date"), "2026-03-01", "2026-03-10")
        );

        List<Payment> payments = session.createQuery(cq).getResultList();

        System.out.println("Payments in Date Range:");

        for(Payment p : payments)
        {
            System.out.println(p.getId() + " " + p.getAmount() + " " + p.getDate());
        }
        
        CriteriaQuery<Double> maxQuery = cb.createQuery(Double.class);

        Root<Payment> maxRoot = maxQuery.from(Payment.class);

        maxQuery.select(cb.max(maxRoot.get("amount")));

        Double maxAmount = session.createQuery(maxQuery).getSingleResult();

        System.out.println("Maximum Payment: " + maxAmount);
        
        CriteriaQuery<Double> minQuery = cb.createQuery(Double.class);

        Root<Payment> minRoot = minQuery.from(Payment.class);

        minQuery.select(cb.min(minRoot.get("amount")));

        Double minAmount = session.createQuery(minQuery).getSingleResult();

        System.out.println("Minimum Payment: " + minAmount);
        
        CriteriaQuery<Double> avgQuery = cb.createQuery(Double.class);

        Root<Payment> avgRoot = avgQuery.from(Payment.class);

        avgQuery.select(cb.avg(avgRoot.get("amount")));

        Double avgAmount = session.createQuery(avgQuery).getSingleResult();

        System.out.println("Average Payment: " + avgAmount);
        session.close();
    }
}