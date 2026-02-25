export interface User {
  
  firstName: string;

  lastName: string;
  
  userName: string;
  
  password: string;
  
  registrationDate: Date;
  
  email: string;

  userToken: string;
  
  userTokenExpiryTime: Date;
}
