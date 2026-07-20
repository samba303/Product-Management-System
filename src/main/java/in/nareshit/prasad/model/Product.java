package in.nareshit.prasad.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="prodtab")
public class Product {
	@Id
	@Column(name="pid", length=10)
	@GeneratedValue
	private Integer prodId;
	
	@Column(name="pcode", length=10)
	private String prodCode;
	
	@Column(name="pcost", length=10)
	private BigDecimal prodCost;
	
	@Column(name="pven", length=10)
	private String prodVen;
	
	@Column(name="pnote", length=10)
	private String prodNote;
	
	@Column(name="pgst", length=10)
	private BigDecimal prodGst;
	
	@Column(name="pdisc", length=10)
	private BigDecimal prodDisc;
}
