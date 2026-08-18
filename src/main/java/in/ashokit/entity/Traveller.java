package in.ashokit.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Travellers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Traveller {

	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private Integer tid;
	@Column(length = 100)
	private String tname;
	private String taddrs;
	private LocalDate dob;
	private long mobileNo;

}
