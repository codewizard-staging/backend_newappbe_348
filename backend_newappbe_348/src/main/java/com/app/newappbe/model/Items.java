fpackage com.app.newappbe.model;


import lombok.Data;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.Table;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;


 
import com.app.newappbe.model.Document;
import com.app.newappbe.model.Items;
import com.app.newappbe.model.Vendor;
import com.app.newappbe.model.OrderAlert;
import com.app.newappbe.model.Inventory;
import com.app.newappbe.model.PurchaseOrder;
import com.app.newappbe.model.Restuarant;
import com.app.newappbe.enums.ItemType;
import com.app.newappbe.converter.ItemTypeConverter;
import com.app.newappbe.converter.DurationConverter;
import com.app.newappbe.converter.UUIDToByteConverter;
import com.app.newappbe.converter.UUIDToStringConverter;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmFunction;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.time.Duration;
import java.time.LocalDate;
import java.sql.Timestamp;
import java.sql.Time;
import java.util.List;
import java.util.Objects;

import javax.persistence.AttributeOverride;
import javax.persistence.AttributeOverrides;
import javax.persistence.CascadeType;
import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.DiscriminatorValue;
import javax.persistence.ElementCollection;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Lob;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmMediaStream;

@Entity(name = "Items")
@Table(name = "\"Items\"", schema =  "\"newappbe_554\"")
@Data
                        
public class Items {
	public Items () {   
  }
	  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "\"ItemId\"", nullable = true )
  private Integer itemId;
	  
  @Column(name = "\"ItemName\"", nullable = true )
  private String itemName;
  
	  
  @Column(name = "\"ItemDescription\"", nullable = true )
  private String itemDescription;
  
	  
  @Column(name = "\"ItemImage\"", nullable = true )
  private String itemImage;
  
	  
  @Column(name = "\"ItemType\"", nullable = true )
  private String itemType;
  
  
  
  
   
	
@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"ItemsStock\"",
            joinColumns = @JoinColumn( name="\"ItemId\""),
            inverseJoinColumns = @JoinColumn( name="\"InventoryId\""), schema = "\"newappbe_554\"")
private List<Inventory> stock = new ArrayList<>();


@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"ItemsItemimage\"",
            joinColumns = @JoinColumn( name="\"ItemId\""),
            inverseJoinColumns = @JoinColumn( name="\"DocId\""), schema = "\"newappbe_554\"")
private List<Document> itemimage = new ArrayList<>();
  
  
  
  
  
  
  
  
  
  @Override
  public String toString() {
	return "Items [" 
  + "ItemId= " + itemId  + ", " 
  + "ItemName= " + itemName  + ", " 
  + "ItemDescription= " + itemDescription  + ", " 
  + "ItemImage= " + itemImage  + ", " 
  + "ItemType= " + itemType 
 + "]";
	}
	
}
