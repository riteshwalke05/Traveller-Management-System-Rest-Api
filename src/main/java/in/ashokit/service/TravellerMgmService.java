package in.ashokit.service;

import java.util.List;

import in.ashokit.entity.Traveller;

public interface TravellerMgmService {
	public String registerTraveller(Traveller traveller);
	public List<Traveller> showAllTravellers();
}
