import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { RegisterUserComponent } from './components/register-user/register-user.component';
import { UserLoginComponent } from './components/user-login/user-login.component';
import { HomeComponent } from './components/home/home.component';
import { RecoverCredentialsComponent } from './components/recover-credentials/recover-credentials.component';
import { RecoverCredentialsConfirmationComponent } from './components/recover-credentials-confirmation/recover-credentials-confirmation.component';
import { MainPageComponent } from './components/home/main-page/main-page.component';
import { AccountTypesComponent } from './components/home/account-types/account-types.component';
import { ManageAccountsComponent } from './components/home/manage-accounts/manage-accounts.component';
import { TransactionCategoriesComponent } from './components/home/transaction-categories/transaction-categories.component';
import { TransactionsComponent } from './components/home/transactions/transactions.component';
import { BillingComponent } from './components/home/billing/billing.component';
import { PlanningComponent } from './components/home/planning/planning.component';

const routes: Routes = [
  { path: '', component: UserLoginComponent},
  { path: 'register-user', component: RegisterUserComponent },
  { path: 'user-login', component: UserLoginComponent },
  { path: 'home', component: HomeComponent,
    children: [
      {path: '', component: MainPageComponent},
      {path: 'account-types', component: AccountTypesComponent},
      {path: 'manage-accounts', component: ManageAccountsComponent},
      {path: 'transaction-categories', component: TransactionCategoriesComponent},
      {path: 'transactions', component: TransactionsComponent},
      {path: 'billing', component: BillingComponent},
      {path: 'planning', component: PlanningComponent}
    ] 
  },
  { path: 'recover-credentials', component: RecoverCredentialsComponent },
  { path: 'recover-credentials-confirmation', component: RecoverCredentialsConfirmationComponent }
];

@NgModule({
  imports: [RouterModule.forRoot(routes, { relativeLinkResolution: 'legacy' })],
  exports: [RouterModule]
})
export class AppRoutingModule { }
