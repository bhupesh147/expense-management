import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RejectExpenseComponent } from './reject-expense.component';

describe('RejectExpenseComponent', () => {
  let component: RejectExpenseComponent;
  let fixture: ComponentFixture<RejectExpenseComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RejectExpenseComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(RejectExpenseComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
