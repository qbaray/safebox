import { Injectable } from '@angular/core';
import { MessageService } from 'primeng/api';

@Injectable({
  providedIn: 'root'
})
export class AlertServiceService extends MessageService {

  constructor(private messageService: MessageService) {
    super();
  }

  showSuccess(msg) {
    this.messageService.add({ severity: 'success', summary: '', detail: msg });
  }

  showInfo(msg) {
    this.messageService.add({ severity: 'info', summary: '', detail: msg });
  }

  showError(msg) {
    this.messageService.add({ severity: 'error', summary: '', detail: msg });
  }

  showWarn(msg) {    
    this.messageService.add({ severity: 'warn', summary: '', detail: msg });
  }

  clear() {
    this.messageService.clear();
  }
}
