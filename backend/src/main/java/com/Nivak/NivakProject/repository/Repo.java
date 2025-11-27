package com.Nivak.NivakProject.repository;

import com.Nivak.NivakProject.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repo extends JpaRepository <Product, Integer> {
}
