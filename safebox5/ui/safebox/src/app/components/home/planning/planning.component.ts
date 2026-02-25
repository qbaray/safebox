import { Component, OnInit } from '@angular/core';
import { UsersService } from 'src/app/services/usersServices/users.service';
import { ProtectedComponent } from '../common/ProtectedComponent';

@Component({
  selector: 'planning',
  templateUrl: './planning.component.html',
  styleUrls: ['./planning.component.scss']
})
export class PlanningComponent extends ProtectedComponent implements OnInit {

  constructor(userService: UsersService) {
    super(userService);
    this.pageTitle = "Planning";
  }

  ngOnInit(): void {
  }

}
