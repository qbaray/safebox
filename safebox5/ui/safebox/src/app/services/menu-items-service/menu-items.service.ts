import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class MenuItemsService {

  constructor() { }

  loadMenuItems() {
    return [
      {
        label: 'Accounts',        
        items: [            
            {
                label: 'Account Types',
                routerLink: "/home/account-types"            
            },
            {
                label: 'Manage Accounts',
                routerLink: "/home/manage-accounts"
            }
        ],expanded: true
        },
        {
        label: 'Transactions',
        items: [
            {
                label: 'Manage Categories',
                routerLink: "/home/transaction-categories"
            },
            {
                label: 'View Transactions',
                routerLink: "/home/transactions"
            }
        ]
        },
        {
        label: 'Billing',        
        items: [
            {
                label: 'Manage/Pay Bills',              
                routerLink: "/home/billing"    
            }
        ]
        },
        {
        label: 'Planning',
        items: [
              {
                  label: 'Manage Planning',
                  routerLink: "/home/planning"    
              }
          ]
        }
    ] ;
  }
}
