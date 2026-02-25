$( "#appaccordion" ).accordion({
  beforeActivate: function( event, ui ) {	  
	  var oldHeader = document.getElementById("td_" + ui.oldHeader.attr('id'));
	  var newHeader = document.getElementById("td_" + ui.newHeader.attr('id'));
	  oldHeader.style.backgroundColor = "#435970";
	  newHeader.style.backgroundColor = "#f66e55";
  },
  create: function( event, ui ) {	  
	  var activeHeader = document.getElementById("td_" + ui.header.attr('id'));
	  activeHeader.style.backgroundColor = "#f66e55";	 
  }
});