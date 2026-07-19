import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { ExpenseService } from '../../core/services/expense.service';
import { Expense } from '../../core/models/expense';

import { MatTableModule } from '@angular/material/table';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatTooltipModule } from '@angular/material/tooltip';

import { MatDialog, MatDialogModule } from '@angular/material/dialog';
import { AddExpenseComponent } from './add-expense/add-expense.component';
import { DeleteExpenseComponent } from './delete-expense/delete-expense.component';
import { ConfirmationDialogService } from '../../core/services/confirmation-dialog.service';
import { SkeletonLoaderComponent } from '../../shared/components/skeleton-loader/skeleton-loader.component';

@Component({
  selector: 'app-expense',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatTableModule,
    MatButtonModule,
    MatIconModule,
    MatProgressSpinnerModule,
    MatTooltipModule,
    MatDialogModule,
    AddExpenseComponent,
    SkeletonLoaderComponent
  ],
  templateUrl: './expense.component.html',
  styleUrl: './expense.component.scss'
})
export class ExpenseComponent implements OnInit {

  private expenseService = inject(ExpenseService);
  private dialog = inject(MatDialog);
  
private confirmation = inject(ConfirmationDialogService);
 

  expenses: Expense[] = [];
  

  loading = false;

  searchKeyword = '';

 displayedColumns = [

  'title',
  'category',
  'amount',
  'date',
  'payment',
  'status',
  'actions'

];

  ngOnInit(): void {
    this.loadExpenses();
    
  }

  loadExpenses(): void {

    this.loading = true;

    this.expenseService.getAll().subscribe({

      next: response => {

        this.expenses = response.data;

        this.loading = false;

      },

      error: () => {

        this.loading = false;

      }

    });

  }

  refresh(): void {

    this.loadExpenses();

  }

  onSearch(): void {

    console.log(this.searchKeyword);

    // Backend implementation later

  }

editExpense(expense: Expense): void {

  const dialogRef = this.dialog.open(AddExpenseComponent, {

    width: '900px',

    disableClose: true,

    data: expense

  });

dialogRef.afterClosed().subscribe(result => {

    if (!result) {
      return;
    }

    this.loading = true;

    this.expenseService
        .update(result.id!, result)
        .subscribe({

            next: () => {

                this.loadExpenses();

            },

            error: () => {

                this.loading = false;

            }

        });

});

}

deleteExpense(expense: Expense) {

    this.confirmation.open({

        title: 'Delete Expense',

        message: 'Are you sure you want to delete this expense?',

        icon: 'delete',

        confirmText: 'Delete',

        cancelText: 'Cancel'

    }).subscribe(result => {

        if (!result) {
            return;
        }

        this.loading = true;

        this.expenseService
            .delete(expense.id!)
            .subscribe({

                next: () => {

                    this.loadExpenses();

                },

                error: () => {

                    this.loading = false;

                }

            });

    });

}

  openAddExpenseDialog(): void {

  const dialogRef = this.dialog.open(AddExpenseComponent, {

    width: '800px',

    maxWidth: '95vw',

    disableClose: true,

    autoFocus: false

  });

 dialogRef.afterClosed().subscribe(result => {

    if (!result) {
      return;
    }

    this.loading = true;

    this.expenseService.create(result).subscribe({

      next: () => {

        this.loadExpenses();

      },

      error: () => {

        this.loading = false;

      }

    });

});

}

}