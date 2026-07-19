import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatTooltipModule } from '@angular/material/tooltip';
import { SkeletonLoaderComponent } from '../../../shared/components/skeleton-loader/skeleton-loader.component';
import { inject } from '@angular/core';
import { Expense } from '../../../core/models/expense';
import { ExpenseApprovalService } from '../../../core/services/expense-approval.service';

import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { ConfirmationDialogService } from '../../../core/services/confirmation-dialog.service';
import { MatDialog } from '@angular/material/dialog';
import { RejectExpenseComponent } from '../../../shared/components/reject-expense/reject-expense.component';



@Component({
  selector: 'app-expense-approval',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatTableModule,
    MatButtonModule,
    MatIconModule,
    MatTooltipModule,
    SkeletonLoaderComponent,
    MatSnackBarModule
  ],
  templateUrl: './expense-approval.component.html',
  styleUrl: './expense-approval.component.scss'
})
export class ExpenseApprovalComponent implements OnInit {

  loading = false;

  searchKeyword = '';

  displayedColumns = [
    'title',
    'employee',
    'category',
    'amount',
    'date',
    'status',
    'actions'
  ];

  expenses: Expense[] = [];

  private expenseApprovalService = inject(ExpenseApprovalService);
  private confirmation = inject(ConfirmationDialogService);
private snackBar = inject(MatSnackBar);
private dialog = inject(MatDialog);

  ngOnInit(): void {
    this.refresh();
  }

refresh(): void {

    this.loadPendingExpenses();

}

  loadPendingExpenses(): void {

    this.loading = true;

    this.expenseApprovalService
        .getPendingExpenses()
        .subscribe({

            next: response => {

                this.expenses = response.data;

                this.loading = false;

            },

            error: () => {

                this.loading = false;

            }

        });

}

onSearch(): void {

    console.log(this.searchKeyword);

}

approve(expense: Expense): void {

  this.confirmation.open({

    title: 'Approve Expense',

    message: `Approve "${expense.title}"?`,

    icon: 'check_circle',

    confirmText: 'Approve',

    cancelText: 'Cancel'

  }).subscribe(result => {

    if (!result) {

      return;

    }

    this.expenseApprovalService
      .approveExpense(expense.id!)
      .subscribe({

        next: response => {

          this.snackBar.open(

            response.message,

            'Close',

            {

              duration: 3000

            }

          );

          this.loadPendingExpenses();

        },

        error: error => {

          this.snackBar.open(

            error.error?.message || 'Unable to approve expense',

            'Close',

            {

              duration: 3000

            }

          );

        }

      });

  });

}
reject(expense: Expense): void {

  const dialogRef = this.dialog.open(

    RejectExpenseComponent,

    {

      width: '550px',

      disableClose: true,

      data: expense

    }

  );

  dialogRef.afterClosed().subscribe(result => {

    if (!result) {

      return;

    }

    this.expenseApprovalService

      .rejectExpense(

        expense.id!,

        result.rejectionReason

      )

      .subscribe({

        next: response => {

          this.snackBar.open(

            response.message,

            'Close',

            {

              duration: 3000

            }

          );

          this.loadPendingExpenses();

        },

        error: error => {

          this.snackBar.open(

            error.error?.message ||

            'Unable to reject expense',

            'Close',

            {

              duration: 3000

            }

          );

        }

      });

  });

}

}