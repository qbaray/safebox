import { animate, animateChild, group, query, state, style, transition, trigger } from "@angular/animations";

export const routeAnimations =
  trigger('routeAnimations', [
    transition('* <=> *', [style({ position: 'relative' }),
    query(':enter, :leave', [
      style({
        position: 'relative',
        top: 0,
        left: 0,
        width: '100%'
      })
    ], { optional: true }),
    query(':enter', [style({ left: '0%', opacity: 0 })], { optional: true }),
    query(':leave', animateChild(), { optional: true }),
    group([
      query(':leave', [animate('0.3s ease-out', style({ left: '100%', opacity: 0 }))], { optional: true }),
      query(':enter', [animate('0.3s ease-out', style({ left: '0%', opacity: 1 }))], { optional: true })
     ]),
     query(':enter', animateChild())]),
]);

export const hideShowAnimation  =
trigger('hideShowAnimation', [
  state('true' , style({ opacity: 1 })), 
  state('false', style({ opacity: 0 })),
  transition('0 => 1', animate('.5s')),
  transition('1 => 0', animate('.9s'))
]);