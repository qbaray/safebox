import { Component, OnInit } from '@angular/core';
import { UsersService } from 'src/app/services/usersServices/users.service';
import { ProtectedComponent } from '../common/ProtectedComponent';

@Component({
  selector: 'manage-accounts',
  templateUrl: './manage-accounts.component.html',
  styleUrls: ['./manage-accounts.component.scss']
})
export class ManageAccountsComponent extends ProtectedComponent implements OnInit {

  constructor(userService: UsersService) {
    super(userService);
    this.pageTitle = "Accounts";
  }

  ngOnInit(): void {
  }

}
