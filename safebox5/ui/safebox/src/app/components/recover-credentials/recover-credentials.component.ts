import { Component, OnInit } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';
import { UsersService } from '../../services/usersServices/users.service';
import { AlertServiceService } from '../../services/alerts/alert-service.service';
import { Router } from '@angular/router';

@Component({
  selector: 'recover-credentials',
  templateUrl: './recover-credentials.component.html',
  styleUrls: ['./recover-credentials.component.scss']
})
export class RecoverCredentialsComponent implements OnInit {

  recoverCredentialsForm: FormGroup;
  email: FormControl;

  constructor(private userService: UsersService, private router: Router, private alertService: AlertServiceService) { }

  ngOnInit(): void {
    this.recoverCredentialsForm = new FormGroup({      
      email: new FormControl("", Validators.compose([
        Validators.required,
        Validators.email
      ]))
    });
  }

  onRecoverCredentialsFormSubmit(formData) {
    console.log("recover credentials for " + formData.email);
    this.userService.recovedCredentials(formData.email)
      .subscribe(
        data => {
          console.log(data);
          if (data.failed) {
            console.error(data.responseMessage);
            this.alertService.showError(data.responseMessage);                     
          } else {
            console.log(data.responseMessage);
            this.router.navigate(['/recover-credentials-confirmation']);
          }
        }, err => {
          this.alertService.showError(err.message);
          console.error(err.message);
        }
      );
  }
}
