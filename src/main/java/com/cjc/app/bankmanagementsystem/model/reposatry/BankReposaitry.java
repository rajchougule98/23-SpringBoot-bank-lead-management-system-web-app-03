package com.cjc.app.bankmanagementsystem.model.reposatry;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.cjc.app.bankmanagementsystem.model.model.Custmore;

@Repository
public interface BankReposaitry extends CrudRepository<Custmore,Integer> {

}
