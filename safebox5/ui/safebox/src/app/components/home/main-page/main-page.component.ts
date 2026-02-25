import { Component, OnInit } from '@angular/core';
import { UsersService } from 'src/app/services/usersServices/users.service';
import { ProtectedComponent } from '../common/ProtectedComponent';

@Component({
  selector: 'main-page',
  templateUrl: './main-page.component.html',
  styleUrls: ['./main-page.component.scss']
})
export class MainPageComponent extends ProtectedComponent implements OnInit {

  constructor(userService: UsersService) {
    super(userService);
    this.pageTitle = "Home";
  }

  ngOnInit(): void {    
    
  }
}
