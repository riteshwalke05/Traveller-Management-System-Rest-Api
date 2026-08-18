package in.ashokit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.entity.Traveller;

public interface TravellerRepository extends JpaRepository<Traveller, Integer> {

}
