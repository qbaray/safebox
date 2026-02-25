import { Component, OnInit } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';
import { UsersService } from '../../services/usersServices/users.service';
import { Router } from '@angular/router';
import { AlertServiceService } from '../../services/alerts/alert-service.service';

@Component({
  selector: 'register-user',
  templateUrl: './register-user.component.html',
  styleUrls: ['./register-user.component.scss']
})
export class RegisterUserComponent implements OnInit {

  registerUserForm: FormGroup;
  firstName: FormControl;
  lastName: FormControl;
  userName: FormControl;
  password: FormControl;
  email: FormControl; 

  constructor(private userService: UsersService, 
              private router: Router, 
              private alertService: AlertServiceService) { }

  ngOnInit(): void {
    this.registerUserForm = new FormGroup({
      userName: new FormControl("", Validators.compose([
        Validators.required
      ])),
      password: new FormControl("", Validators.compose([
        Validators.required
      ])),
      firstName: new FormControl("", Validators.compose([
        Validators.required
      ])),
      lastName: new FormControl("", Validators.compose([
        Validators.required
      ])),
      email: new FormControl("", Validators.compose([
        Validators.required,
        Validators.email
      ]))
    });
  }

  onRegisterUserFormSubmit(formData) {
    this.userService.registerUser(formData.firstName, formData.lastName, 
      formData.userName, formData.password, formData.email)
      .subscribe(
        data => {
          console.log(data);
          if (data.failed) {
            console.error(data.responseMessage);
            this.alertService.showError(data.responseMessage);
          } else {
            console.log(data.responseMessage);
            this.alertService.showInfo(data.responseMessage);
            setTimeout(() => {              
              this.router.navigate(['/home']);
            this.alertService.showInfo("Welcome " + formData.firstName);
            },1500);            
          }
        }, err => {
          this.alertService.showError(err.message);
          console.error(err.message);
        }
      );
  }
}
