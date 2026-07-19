import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';

import {
  FormControl,
  FormGroup,
  ReactiveFormsModule,
  Validators
} from '@angular/forms';

import {
  MAT_DIALOG_DATA,
  MatDialogModule,
  MatDialogRef
} from '@angular/material/dialog';

import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { MatIconModule } from '@angular/material/icon';
import { MatFormFieldModule } from '@angular/material/form-field';

@Component({
  selector: 'app-reject-expense',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatDialogModule,
    MatButtonModule,
    MatInputModule,
    MatIconModule,
    MatFormFieldModule
  ],
  templateUrl: './reject-expense.component.html',
  styleUrl: './reject-expense.component.scss'
})
export class RejectExpenseComponent {

  dialogRef = inject(MatDialogRef<RejectExpenseComponent>);

  data = inject(MAT_DIALOG_DATA);

  rejectForm = new FormGroup({

    rejectionReason: new FormControl('', [

      Validators.required,

      Validators.maxLength(500)

    ])

  });

  cancel(): void {

    this.dialogRef.close();

  }

  reject(): void {

    if (this.rejectForm.invalid) {

      this.rejectForm.markAllAsTouched();

      return;

    }

    this.dialogRef.close({

      rejectionReason:
        this.rejectForm.value.rejectionReason

    });

  }

}