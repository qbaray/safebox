import { Component, OnInit } from '@angular/core';
import {MenuItem} from 'primeng/api';
import { MenuItemsService } from 'src/app/services/menu-items-service/menu-items.service';

@Component({
  selector: 'left-nav-menu',
  templateUrl: './left-nav-menu.component.html',
  styleUrls: ['./left-nav-menu.component.scss']
})
export class LeftNavMenuComponent implements OnInit {

  items: MenuItem[];

  constructor(private menuItemsService: MenuItemsService) { }

  ngOnInit(): void {

    this.items = this.menuItemsService.loadMenuItems();
  }

}
