package com.app.newappbe.model.jointable;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmIgnore;
import lombok.Data;
import javax.persistence.*;

import com.app.newappbe.model.Document;
import com.app.newappbe.model.Items;
import com.app.newappbe.model.Vendor;
import com.app.newappbe.model.OrderAlert;
import com.app.newappbe.model.Inventory;
import com.app.newappbe.model.PurchaseOrder;
import com.app.newappbe.model.Restuarant;
import com.app.newappbe.enums.ItemType;
import com.app.newappbe.converter.ItemTypeConverter;

@Entity(name = "ItemsItemimage")
@Table(schema = "\"newappbe_554\"", name = "\"ItemsItemimage\"")
@Data
public class ItemsItemimage{

 	@Id
    @Column(name = "\"Id\"")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
	
	@Column(name = "\"ItemId\"")
	private Integer itemId;

    
    @Column(name = "\"DocId\"")
    private Integer docId;
 
}