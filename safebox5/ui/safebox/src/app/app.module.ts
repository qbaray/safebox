import { BrowserModule } from '@angular/platform-browser';
import { NgModule } from '@angular/core';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { HomeComponent } from './components/home/home.component';
import { RegisterUserComponent } from './components/register-user/register-user.component';
import { UserLoginComponent } from './components/user-login/user-login.component';
import { ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { MessageService } from 'primeng/api';
import { MessagesModule } from 'primeng/messages';
import { RecoverCredentialsComponent } from './components/recover-credentials/recover-credentials.component';
import { RecoverCredentialsConfirmationComponent } from './components/recover-credentials-confirmation/recover-credentials-confirmation.component';
import { MainPageComponent } from './components/home/main-page/main-page.component';
import { LeftNavMenuComponent } from './components/home/left-nav/left-nav-menu.component';
import { MenuBarComponent } from './components/home/menu-bar/menu-bar.component';
import {PanelMenuModule} from 'primeng/panelmenu';
import {MenubarModule} from 'primeng/menubar';
import { LeftNavDynamicHeightDirective } from './components/home/left-nav/directives/left-nav-dynamic-height.directive';
import { AccountTypesComponent } from './components/home/account-types/account-types.component';
import { ManageAccountsComponent } from './components/home/manage-accounts/manage-accounts.component';
import { TransactionCategoriesComponent } from './components/home/transaction-categories/transaction-categories.component';
import { TransactionsComponent } from './components/home/transactions/transactions.component';
import { BillingComponent } from './components/home/billing/billing.component';
import { PlanningComponent } from './components/home/planning/planning.component';
import { LoggedinUserInfoComponent } from './components/home/loggedin-user-info/loggedin-user-info.component'
import {PanelModule} from 'primeng/panel';


@NgModule({
  declarations: [
    AppComponent,
    HomeComponent,
    RegisterUserComponent,
    UserLoginComponent,
    RecoverCredentialsComponent,
    RecoverCredentialsConfirmationComponent,
    MainPageComponent,
    LeftNavMenuComponent,
    MenuBarComponent,
    LeftNavDynamicHeightDirective,
    AccountTypesComponent,
    ManageAccountsComponent,
    TransactionCategoriesComponent,
    TransactionsComponent,
    BillingComponent,
    PlanningComponent,
    LoggedinUserInfoComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    ReactiveFormsModule,
    HttpClientModule,
    CommonModule,
    FormsModule,
    BrowserAnimationsModule,    
    MessagesModule,
    PanelMenuModule,
    MenubarModule,
    PanelModule
  ],
  providers: [MessageService],
  bootstrap: [AppComponent]
})
export class AppModule { }
