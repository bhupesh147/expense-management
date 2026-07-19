import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import {
  FormControl,
  FormGroup,
  ReactiveFormsModule,
  Validators
} from '@angular/forms';

import { MatDialogModule } from '@angular/material/dialog';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatDialogRef } from '@angular/material/dialog';
import { inject } from '@angular/core';

import {
  MatDatepickerModule
} from '@angular/material/datepicker';
import {
  MatNativeDateModule
} from '@angular/material/core';
import { MatIconModule } from '@angular/material/icon';
import {
  MatFormFieldModule
} from '@angular/material/form-field';
import { MAT_DIALOG_DATA } from '@angular/material/dialog';
import { CategoryService } from '../../../core/services/category.service';
import { Category } from '../../../core/models/category';

@Component({
  selector: 'app-add-expense',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,

    MatDialogModule,
    MatButtonModule,
    MatInputModule,
    MatSelectModule,
    MatDatepickerModule,
    MatNativeDateModule,
    MatIconModule,
    MatFormFieldModule
  ],
  templateUrl: './add-expense.component.html',
  styleUrl: './add-expense.component.scss'
})
export class AddExpenseComponent implements OnInit{

   private dialogRef = inject(MatDialogRef<AddExpenseComponent>);
   private dialogData = inject(MAT_DIALOG_DATA, { optional: true});
   private categoryService = inject(CategoryService);
   isSaving = false; 
   isEditMode = false;
   maxDate = new Date();

 categories: Category[] = [];

  paymentMethods = [
    'CASH',
    'CREDIT CARD',
    'DEBIT CARD',
    'UPI',
    'NET BANKING'
  ];

  expenseForm = new FormGroup({

    title: new FormControl('', Validators.required),

    amount: new FormControl(null, [
      Validators.required,
      Validators.min(1)
    ]),

   categoryId: new FormControl<number | null>(null, Validators.required),

    paymentMethod: new FormControl('', Validators.required),

    expenseDate: new FormControl(new Date(), Validators.required),

    description: new FormControl('')
  });

  ngOnInit(): void {

    this.loadCategories();

  if (this.dialogData) {

    this.isEditMode = true;

    this.expenseForm.patchValue(this.dialogData);

  this.expenseForm.patchValue({

    title: this.dialogData.title,

    amount: this.dialogData.amount,

    categoryId: this.dialogData.categoryId,

    paymentMethod: this.dialogData.paymentMethod,

    expenseDate: this.dialogData.expenseDate,

    description: this.dialogData.description

  });

  }
  

}

saveExpense() {

  if (this.expenseForm.invalid) {

    this.expenseForm.markAllAsTouched();

    return;

  }

  if (this.isEditMode) {

    console.log('Update Expense');

    console.log(this.expenseForm.value);

  }

  else {

    console.log('Create Expense');

    console.log(this.expenseForm.value);

  }

  this.dialogRef.close(this.expenseForm.value);

}

cancel(): void {

  this.expenseForm.reset();

  this.dialogRef.close();

}

private loadCategories(): void {

    this.categoryService.getAll().subscribe({

        next: response => {

            this.categories = response.data;

        }

    });

}

}