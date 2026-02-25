import { Component, OnInit } from '@angular/core';
import {MenuItem} from 'primeng/api';
import { MenuItemsService } from 'src/app/services/menu-items-service/menu-items.service';

@Component({
  selector: 'menu-bar',
  templateUrl: './menu-bar.component.html',
  styleUrls: ['./menu-bar.component.scss']
})
export class MenuBarComponent implements OnInit {

  items: MenuItem[];

  constructor(private menuItemsService: MenuItemsService) { }

  ngOnInit(): void {
    this.items = this.menuItemsService.loadMenuItems();
  }

}
