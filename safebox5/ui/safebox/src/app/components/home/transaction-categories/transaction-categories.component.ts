import { Component, OnInit } from '@angular/core';
import { UsersService } from 'src/app/services/usersServices/users.service';
import { ProtectedComponent } from '../common/ProtectedComponent';

@Component({
  selector: 'transaction-categories',
  templateUrl: './transaction-categories.component.html',
  styleUrls: ['./transaction-categories.component.scss']
})
export class TransactionCategoriesComponent extends ProtectedComponent implements OnInit {

  constructor(userService: UsersService) {
    super(userService);
    this.pageTitle = "Categories";
  }

  ngOnInit(): void {
  }

}
