import { Component, OnInit } from '@angular/core';
import { User } from 'src/app/model/schema/User';
import { UsersService } from 'src/app/services/usersServices/users.service';

@Component({
  selector: 'loggedin-user-info',
  templateUrl: './loggedin-user-info.component.html',
  styleUrls: ['./loggedin-user-info.component.scss']
})
export class LoggedinUserInfoComponent implements OnInit {

  loggedInUser: User;

  constructor(private userService: UsersService) { }

  ngOnInit(): void {
    this.loggedInUser = this.userService.getStoredLoggedInUser();
  }

}
