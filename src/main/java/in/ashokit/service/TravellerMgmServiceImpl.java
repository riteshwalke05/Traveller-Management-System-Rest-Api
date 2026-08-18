package in.ashokit.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.entity.Traveller;
import in.ashokit.repository.TravellerRepository;

@Service
public class TravellerMgmServiceImpl implements TravellerMgmService {
	
	@Autowired
	private TravellerRepository travellerRepo;

	@Override
	public String registerTraveller(Traveller traveller) {
		Integer idVal = travellerRepo.save(traveller).getTid();

		return "Traveller Is Svaed This ID :: " + idVal;
	}

	@Override
	public List<Traveller> showAllTravellers() {
		return travellerRepo.findAll()
		        .stream()
		        .sorted(Comparator.comparing(Traveller::getTid))
		        .toList();
	}

}
