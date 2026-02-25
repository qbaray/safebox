function lineChartExtender(){	
	this.cfg.axes.xaxis.tickOptions = {
			fontSize: '7pt',
			textColor: '#000000',
			angle: 0
	}
	
	this.cfg.axes.xaxis.labelOptions = {
			fontSize:'9pt',
				textColor: '#000000'
	}
	
	this.cfg.axes.yaxis.tickOptions = {
			fontSize: '7pt',
			textColor: '#000000'
	}
	
	this.cfg.axes.yaxis.labelOptions = {
			fontSize:'9pt',
				textColor: '#000000'
	}		
	
	this.cfg.seriesDefaults = {		
	          showMarker: false,
	          lineWidth: 0.9,
	          markerOptions: {
	              show: false,
	              size: 1	             
	          },
	          pointLabels: {
	        	  show: false
	          }
	      }
}