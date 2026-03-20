package com.example.Queue.Managenmet.Ration.Shop.rationRepository;

import com.example.Queue.Managenmet.Ration.Shop.ModelRation.Citizen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface citizenRepos extends JpaRepository<Citizen,Long> {
}
