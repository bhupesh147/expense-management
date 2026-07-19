import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';

import {
  MAT_DIALOG_DATA,
  MatDialogModule,
  MatDialogRef
} from '@angular/material/dialog';

import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';

@Component({
  selector: 'app-delete-expense',
  standalone: true,
  imports: [
    CommonModule,
    MatDialogModule,
    MatButtonModule,
    MatIconModule
  ],
  templateUrl: './delete-expense.component.html',
  styleUrl: './delete-expense.component.scss'
})
export class DeleteExpenseComponent {

  readonly expense = inject(MAT_DIALOG_DATA);

  private dialogRef =
    inject(MatDialogRef<DeleteExpenseComponent>);

  cancel() {

    this.dialogRef.close();

  }

  confirmDelete() {

    this.dialogRef.close(true);

  }

}