import { Component, OnInit, Input } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';
import { UsersService } from '../../services/usersServices/users.service';
import { Router } from '@angular/router';
import { AlertServiceService } from '../../services/alerts/alert-service.service';
import { StorageService } from 'src/app/services/storageService/storage.service';
import { User } from 'src/app/model/schema/User';


@Component({
  selector: 'user-login',  
  templateUrl: './user-login.component.html',
  styleUrls: ['./user-login.component.scss']
})
export class UserLoginComponent implements OnInit {

  loginForm: FormGroup;
  userName: FormControl;
  password: FormControl;    

  constructor(private safeboxService: UsersService, 
              private router: Router, 
              private alertService: AlertServiceService,
              private storageService: StorageService) { }

  ngOnInit(): void {
    this.storageService.remove("loggedUser");
    this.loginForm = new FormGroup({
      userName: new FormControl("", Validators.compose([
        Validators.required
      ])),
      password: new FormControl("", Validators.compose([
        Validators.required
      ]))
    });
  }  

  onLoginFormSubmit(data) {
    let user: User; // = {firstName, ""};
    this.storageService.add("loggedUser", user);               
    this.router.navigate(['/home']);
    /*this.safeboxService.validateCredentials(data.userName, data.password)
      .subscribe(
        data => {
          console.log(data);       
          if (data.failed) {
            console.error(data.responseMessage);
            this.alertService.showError(data.responseMessage);
          } else {         
            console.log(data);
            if(data.failed) {
              this.alertService.showError(data.responseMessage);
              console.error(data.responseMessage);      
            } else {
              this.storageService.add("loggedUser",data.user);               
              this.router.navigate(['/home']);
            }
          }
        }, err => {
          this.alertService.showError(err.message);
          console.error(err.message);          
        }
      );*/
  }
}
