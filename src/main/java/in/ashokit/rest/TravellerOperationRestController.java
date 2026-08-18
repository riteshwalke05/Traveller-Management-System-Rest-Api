package in.ashokit.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ashokit.entity.Traveller;
import in.ashokit.service.TravellerMgmService;

@RestController
@RequestMapping("/Traveller-API")
public class TravellerOperationRestController {

	@Autowired
	private TravellerMgmService travellerService;

	// End Points Developements

	@PostMapping("/save")
	public ResponseEntity<String> saveProduct(@RequestBody Traveller traveller) {
		try {
			// useService
			String msg = travellerService.registerTraveller(traveller);
			return new ResponseEntity<String>(msg, HttpStatus.CREATED);

		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@GetMapping("/all")
	public ResponseEntity<?> findAllTravellers() {
		try {
			List<Traveller> allTravellers = travellerService.showAllTravellers();
			return new ResponseEntity<List<Traveller>>(allTravellers, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
