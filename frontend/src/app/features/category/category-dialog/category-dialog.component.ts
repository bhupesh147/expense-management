import { CommonModule } from '@angular/common';
import { Component, Inject, OnInit } from '@angular/core';
import {
  FormControl,
  FormGroup,
  NonNullableFormBuilder,
  ReactiveFormsModule,
  Validators
} from '@angular/forms';

import {
  MAT_DIALOG_DATA,
  MatDialogModule,
  MatDialogRef
} from '@angular/material/dialog';

import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatSelectModule } from '@angular/material/select';
import { MatOptionModule } from '@angular/material/core';
import {
  Category,
  CreateCategoryRequest
} from '../../../core/models/category';


export interface CategoryDialogData {

  title: string;

  buttonText: string;

  category?: Category;

}

type CategoryForm = FormGroup<{

  name: FormControl<string>;

  description: FormControl<string>;

  icon: FormControl<string>;

}>;

@Component({
  selector: 'app-category-dialog',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatDialogModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatIconModule,
    MatSelectModule,
    MatOptionModule
  ],
  templateUrl: './category-dialog.component.html',
  styleUrls: ['./category-dialog.component.scss']
})
export class CategoryDialogComponent implements OnInit {

  categoryForm!: CategoryForm;

  readonly icons: string[] = [

    'flight',
    'restaurant',
    'local_gas_station',
    'shopping_bag',
    'business_center',
    'hotel',
    'school',
    'laptop',
    'receipt',
    'inventory_2',
    'credit_card',
    'folder',
    'payments',
    'directions_car',
    'medical_services',
    'fitness_center',
    'phone_android',
    'home',
    'redeem'

  ];

  constructor(

    private fb: NonNullableFormBuilder,

    private dialogRef: MatDialogRef<CategoryDialogComponent>,

    @Inject(MAT_DIALOG_DATA)
    public data: CategoryDialogData

  ) { }

  ngOnInit(): void {

    this.categoryForm = this.fb.group({

      name: [

        this.data.category?.name ?? '',

        [
          Validators.required,
          Validators.maxLength(100),
          Validators.pattern(/.*\S.*/)
        ]

      ],

      description: [

        this.data.category?.description ?? '',

        [
          Validators.maxLength(255)
        ]

      ],

      icon: [

        this.data.category?.icon ?? 'folder',

        Validators.required

      ]

    });

  }

  get isEditMode(): boolean {

    return !!this.data.category;

  }

  get name() {

    return this.categoryForm.controls.name;

  }

  get description() {

    return this.categoryForm.controls.description;

  }

  get icon() {

    return this.categoryForm.controls.icon;

  }

onSave(): void {

  if (this.categoryForm.invalid) {

    this.categoryForm.markAllAsTouched();

    return;

  }

  const request: CreateCategoryRequest = {

    name: this.name.value.trim(),

    description: this.description.value.trim(),

    icon: this.icon.value

  };

  this.dialogRef.close(request);

}

  onCancel(): void {

    this.dialogRef.close();

  }

}