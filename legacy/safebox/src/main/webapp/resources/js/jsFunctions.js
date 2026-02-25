jQuery.fn.center = function () {
    this.css("position","absolute");
    this.css("top", Math.max(0, (($(window).height() - $(this).outerHeight()) / 2) + 
                                                $(window).scrollTop()) + "px");
    this.css("left", Math.max(0, (($(window).width() - $(this).outerWidth()) / 2) + 
                                                $(window).scrollLeft()) + "px");
    return this;
}

function getDateFormatted(){
	var cdate = new Date();
	var m = cdate.getMonth() + 1;
	var d = cdate.getDate();
	var y = cdate.getFullYear();
	
	var hh = cdate.getHours();
	var mm = cdate.getMinutes();
	var ss = cdate.getSeconds();
		
	var sdate = "";
	
	if(m<10){
		sdate += "0";
	}	
	sdate += m.toString() + "/";
	
	if(d<10){
		sdate += "0";
	}	
	sdate += d.toString() + "/" + y.toString() + " ";
	
	if(hh<10){
		sdate += "0";
	}	
	sdate += hh.toString() + ":";
	
	if(mm<10){
		sdate += "0";
	}	
	sdate += mm.toString() + ":";
	
	if(ss<10){
		sdate += "0";
	}	
	sdate += ss.toString();
	
	return sdate;
}