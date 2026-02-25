import { Component, OnInit } from '@angular/core';
import { ChildrenOutletContexts, RouterOutlet } from '@angular/router';
import { routeAnimations } from './in-home-page-animation/InHomePageAnimation';

@Component({
  selector: 'home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.scss'],
  animations: [
    routeAnimations
  ]
})
export class HomeComponent implements OnInit {

  childPageTitle: string;

  isOverlappedContainierShown: boolean = false;

  constructor(private contexts: ChildrenOutletContexts) { }

  ngOnInit(): void {
    
  }

  public componentAdded(event) {
    this.childPageTitle = event.pageTitle;
  }

}
