import { Component, OnInit } from '@angular/core';
import { UsersService } from 'src/app/services/usersServices/users.service';
import { ProtectedComponent } from '../common/ProtectedComponent';
import { hideShowAnimation } from '../in-home-page-animation/InHomePageAnimation';

@Component({
  selector: 'account-types',
  templateUrl: './account-types.component.html',
  styleUrls: ['./account-types.component.scss'],
  animations: [
    hideShowAnimation
  ]
})
export class AccountTypesComponent extends ProtectedComponent implements OnInit {
 
  toolbarShown: boolean = false;

  filerShown: boolean = false;

  constructor(userService: UsersService) {
    super(userService);
    this.pageTitle = "Account Types";
  }

  ngOnInit(): void {
    setTimeout(() => {
      this.toolbarShown = true;
    }, 500);
  }

  public toggleFilter() {    
    this.filerShown = !this.filerShown;
  }
}
