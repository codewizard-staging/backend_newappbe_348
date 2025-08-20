package com.app.newappbe.function;

import com.app.newappbe.model.Document;
import com.app.newappbe.model.Items;
import com.app.newappbe.model.Vendor;
import com.app.newappbe.model.OrderAlert;
import com.app.newappbe.model.Inventory;
import com.app.newappbe.model.PurchaseOrder;
import com.app.newappbe.model.Restuarant;
import com.app.newappbe.enums.ItemType;
import com.app.newappbe.converter.ItemTypeConverter;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmFunction;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmParameter;
import com.sap.olingo.jpa.metadata.core.edm.mapper.extension.ODataFunction;
import com.app.newappbe.repository.OrderAlertRepository;
import com.app.newappbe.repository.RestuarantRepository;
import com.app.newappbe.repository.PurchaseOrderRepository;
import com.app.newappbe.repository.ItemsRepository;
import com.app.newappbe.repository.VendorRepository;
import com.app.newappbe.repository.DocumentRepository;
import com.app.newappbe.repository.InventoryRepository;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

@Component
public class JavaFunctions implements ODataFunction {


    
    
}
   
