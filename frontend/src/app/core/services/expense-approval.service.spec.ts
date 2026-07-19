import { TestBed } from '@angular/core/testing';

import { ExpenseApprovalService } from './expense-approval.service';

describe('ExpenseApprovalService', () => {
  let service: ExpenseApprovalService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ExpenseApprovalService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
