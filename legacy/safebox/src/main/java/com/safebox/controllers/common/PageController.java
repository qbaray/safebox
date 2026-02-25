package com.safebox.controllers.common;

import java.io.Serializable;

import javax.faces.component.UIComponent;
import javax.faces.component.UIViewRoot;
import javax.faces.context.FacesContext;

public abstract class PageController implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	public abstract void refresh() throws Exception;
	
	/**
	 * Retrieves screen width
	 * @return
	 */
	public int getScreenWidth(){
		int scWidth = 0;
		
		String sScWidth = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get(getComponentTree("vpWidth"));
				
		try{
			if(sScWidth!=null){
				scWidth = Integer.parseInt(sScWidth);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return scWidth;
	}
	
	private UIComponent findComponentById(String compId, UIComponent comp, UIComponent foundComp){
		if(comp==null){
			comp = (UIViewRoot)FacesContext.getCurrentInstance().getViewRoot();
		}
		
		if(comp.getClientId().equals(compId)){
			foundComp = comp;
		}else{
			for(UIComponent c: comp.getChildren()){
				foundComp = findComponentById(compId, c, foundComp);
			}
		}
		
		return foundComp;
	}
		
	private String findComponentTree(String findId, UIComponent comp, String compId){    		
        if(findId.equals(comp.getId())){
        	compId = comp.getClientId(FacesContext.getCurrentInstance());
        }else{
            for(UIComponent c: comp.getChildren()){
            	compId = findComponentTree(findId, c, compId);
            }
        }
        
        return compId;
    }
    
    public String getComponentTree(String findId){        
        UIViewRoot viewRoot =  FacesContext.getCurrentInstance().getViewRoot();
        
        return findComponentTree(findId, viewRoot, "");           
    }
	
	public abstract void initializeForm() throws Exception;	
}
