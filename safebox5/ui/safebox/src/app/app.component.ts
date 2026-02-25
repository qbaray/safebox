import { Component, HostListener } from '@angular/core';
import { AlertServiceService } from './services/alerts/alert-service.service';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss'],
  host: {
    '(document:click)': 'documentClick($event)',
  } 
})
export class AppComponent {
  title = 'safebox';

  constructor(private alertService: AlertServiceService) {
  }
  
  documentClick(event: MouseEvent) {
    console.log(event);
    this.alertService.clear();
  }
}
