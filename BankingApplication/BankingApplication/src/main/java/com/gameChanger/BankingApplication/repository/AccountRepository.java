package com.gameChanger.BankingApplication.repository;

import com.gameChanger.BankingApplication.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account,Long> {
    Account getById(Long id);
}
