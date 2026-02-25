import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RecoverCredentialsConfirmationComponent } from './recover-credentials-confirmation.component';

describe('RecoverCredentialsConfirmationComponent', () => {
  let component: RecoverCredentialsConfirmationComponent;
  let fixture: ComponentFixture<RecoverCredentialsConfirmationComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ RecoverCredentialsConfirmationComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(RecoverCredentialsConfirmationComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
