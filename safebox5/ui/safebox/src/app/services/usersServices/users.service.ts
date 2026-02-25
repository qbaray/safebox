import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { ServiceResponse } from '../../model/ws/ServiceResponse';
import { AbstractSafeboxService } from '../abstract.safebox.service';
import { HttpClient, HttpParams } from '@angular/common/http';
import { environment } from '../../../environments/environment';
import { User } from '../../model/schema/User';
import { RegisterUserRequest } from '../../model/ws/user/RegisterUserRequest';
import { ValidateUserResponse } from 'src/app/model/ws/user/ValidateUserResponse';
import { EncryptHelper } from 'src/app/utils/EncryptHelper';
import { ValidateUserRequest } from 'src/app/model/ws/user/ValidateUserRequest';
import { StorageService } from '../storageService/storage.service';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root'
})
export class UsersService extends AbstractSafeboxService {  

  private static readonly ROOT = "/users";
  private static readonly LOGIN_VALIDATE = UsersService.ROOT + "/login/validate";
  private static readonly REGISTER_USER = UsersService.ROOT + "/register";
  private static readonly RECOVER_CREDENTIALS = UsersService.ROOT + "/recover";
  private static readonly VALIDATE_TOKEN = UsersService.ROOT + "/token/validate";

  constructor(protected httpClient: HttpClient, 
              private storageService: StorageService, 
              private router: Router) {
    super(httpClient);
  }

  public getStoredLoggedInUser(): User {
    const userJson = this.storageService.get("loggedUser");
    if(userJson == null) {
      return null;
    }
    const user: User = JSON.parse(userJson);
    return user;
  }

  public checkLoggedUser() {
    const userJson = this.storageService.get("loggedUser");
    console.log("loggedUser: " + userJson);
    const user: User = JSON.parse(userJson);
    this.validateToken(user.userToken).subscribe(
      data => {
        console.log(data);
        if (data.failed) {
          console.error(data.responseMessage);          
          this.router.navigate(['/user-login']);
        } 
      }, err => {
        console.error(err.message);          
        this.router.navigate(['/user-login']);
      }
    );    
  }

  private validateToken(token: string): Observable<ServiceResponse> {
    const requestParams = new HttpParams().set("token", token);
    return this.getCall<ServiceResponse>(UsersService.VALIDATE_TOKEN, requestParams);
  }

  public registerUser(firstName: string, lastName: string, userName: string, 
    password: string, email: string): Observable<ServiceResponse> {
    let user: User = this.createUserInstance(firstName, lastName, userName, EncryptHelper.encrypt(password), email);
    console.log(user.firstName);
    let registerUserRequest: RegisterUserRequest = new RegisterUserRequest(user);
    return this.postCall(UsersService.REGISTER_USER, registerUserRequest);
  }

  public createUserInstance(firstName: string, lastName: string, userName: string, password: string, email: string): User {
    let user: User = {} as User;
    user.firstName = firstName;
    user.lastName = lastName;
    user.userName = userName;
    user.password = password;
    user.registrationDate = new Date();
    user.email = email;
    return user;
  }

  public validateCredentials(userName: string, password: string): Observable<ValidateUserResponse> {   
    let validateUserRequest: ValidateUserRequest = new ValidateUserRequest();
    validateUserRequest.userName = userName;
    validateUserRequest.password = EncryptHelper.encrypt(password);    
    return this.postCall(UsersService.LOGIN_VALIDATE, validateUserRequest);
  }

  public recovedCredentials(email: string): Observable<ServiceResponse> {
    const requestParams = new HttpParams().set("email", email);
    return this.getCall<ServiceResponse>(UsersService.RECOVER_CREDENTIALS, requestParams);
  }

  protected resolveRootURI(): string {
    console.log("environment.safeboxServicesURI: " + environment.safeboxServicesURI);
    return environment.safeboxServicesURI;
  }
}
