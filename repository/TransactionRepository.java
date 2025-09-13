package repository;

import model.Transaction;

import java.util.*;

public class TransactionRepository {
    private final List<Transaction> txns = Collections.synchronizedList(new ArrayList<>());

    public void save(Transaction txn) {
        txns.add(txn);
    }

    public List<Transaction> findAll() {
        return new ArrayList<>(txns);
    }
}
