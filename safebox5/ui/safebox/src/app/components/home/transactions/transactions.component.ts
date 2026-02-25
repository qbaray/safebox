import { Component, OnInit } from '@angular/core';
import { UsersService } from 'src/app/services/usersServices/users.service';
import { ProtectedComponent } from '../common/ProtectedComponent';

@Component({
  selector: 'transactions',
  templateUrl: './transactions.component.html',
  styleUrls: ['./transactions.component.scss']
})
export class TransactionsComponent extends ProtectedComponent implements OnInit {

  constructor(userService: UsersService) {
    super(userService);
    this.pageTitle = "Transactions";
  }

  ngOnInit(): void {
  }

}
