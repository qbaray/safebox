package com.safebox.controllers.app.billing;

import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.safebox.controllers.common.EditDialogController;
import com.safebox.repositories.BillDetailRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.jpa.BillDetail;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;

@Named
@RequestScoped
public class BillDetailsController extends EditDialogController<BillDetail, BillController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private BillDetailsForm billDetailsForm;
	
	@Inject
	private BillDetailRepository billDetailService;

	@Inject
	private MessageService messageService;
	
	@Override
	public void save() throws Exception {
		for(BillDetail billDetail: billDetailsForm.getListBillDetails()){
			int billPos = originalContains(billDetail);
			if(billPos >=0){
				if(!billDetailService.equalValues(billDetail.getDetailName(), billDetailsForm.getOriginalBillDetails().get(billPos).getDetailName()) ||
						!billDetailService.equalValues(billDetail.getDetailValue(), billDetailsForm.getOriginalBillDetails().get(billPos).getDetailValue())){
					billDetailService.update(billDetail);
				}
			}else{
				billDetail.setBill(billDetailsForm.getTheBill());
				billDetailService.save(billDetail);
			}				
		}
		
		searchForDeleted();		
		messageService.displayApplicationInfoMessage("Bill Details have successfully been updated");			
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);		
	}
	
	private void searchForDeleted() throws Exception{
		for(BillDetail origDetail: billDetailsForm.getOriginalBillDetails()){
			if(!billDetailsForm.getListBillDetails().contains(origDetail)){
				billDetailService.remove(origDetail);
			}			
		}
	}		
	
	private int originalContains(BillDetail billDetail){
		for(int i=0; i<billDetailsForm.getOriginalBillDetails().size(); i++){
			if(billDetailsForm.getOriginalBillDetails().get(i).equals(billDetail)){
				return i;
			}
		}		
		
		return -1;
	}

	@Override
	public void initializeForm(BillController parentController,BillDetail editModel) {}
	
	public void initializeForm(BillController parentController,List<BillDetail> listDetail, Billing editModel) {		
		billDetailsForm.setParentController(parentController);				
		billDetailsForm.setTheBill(editModel);
		billDetailsForm.setListBillDetails(listDetail);		
		populateOriginalList();
	}

	private void populateOriginalList(){		
		billDetailsForm.setOriginalBillDetails(new ArrayList<BillDetail>());
		
		for(BillDetail billDetail: billDetailsForm.getListBillDetails()){
			billDetailsForm.getOriginalBillDetails().add(billDetail.createCopy());
		}				
	}
	
	@Override
	public void populateEditField() {
		
	}

	@Override
	public BillDetail createModel() {		
		return null;
	}
	
	public void addNewDetail(){
		billDetailsForm.getListBillDetails().add(0, new BillDetail());
	}
	
	public void removeDetail(int rowIndex){		
		billDetailsForm.getListBillDetails().remove(rowIndex);
	}

}
