export interface Expense {

  id?: number;

  title: string;

  description?: string;

  amount: number;

  expenseDate: string;

  paymentMethod: string;

  categoryId: number;

  categoryName?: string;

  // Approval

  status: 'PENDING' | 'APPROVED' | 'REJECTED';

  submittedAt?: string;

  approvedAt?: string;

  rejectedAt?: string;

  rejectionReason?: string;

  approvedById?: number;

  approvedByName?: string;
}

