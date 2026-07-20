import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatIconModule } from '@angular/material/icon';
import { MatDialog } from '@angular/material/dialog';
import { CategoryDialogComponent } from './category-dialog/category-dialog.component';
import { CategoryService } from '../../core/services/category.service';
import { Category, CategoryStatCard } from '../../core/models/category';


@Component({
  selector: 'app-category',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatButtonModule,
    MatFormFieldModule,
    MatInputModule,
    MatIconModule
  ],
  templateUrl: './category.component.html',
  styleUrls: ['./category.component.scss']
})
export class CategoryComponent implements OnInit {


  categories: Category[] = [];

  stats: CategoryStatCard[] = [];

  constructor(
  private dialog: MatDialog,
  private categoryService: CategoryService
) {}

ngOnInit(): void {

    this.loadCategories();

    this.loadStats();

}

loadCategories(){


this.categoryService
.getAll()
.subscribe({

next:(response)=>{


this.categories =
response.data;


},


error:(error)=>{

console.error(
'Category loading failed',
error
);

}


});


}

loadStats(){


this.categoryService
.getStats()
.subscribe({

next:(response)=>{


const stats=response.data;


this.stats=[

{
title:'Total Categories',
value:stats.totalCategories,
icon:'category',
color:'primary'
},

{
title:'Active',
value:stats.activeCategories,
icon:'check_circle',
color:'success'
},

{
title:'Unused',
value:stats.unusedCategories,
icon:'inventory_2',
color:'warning'
}

];


}

});


}

deleteCategory(category: Category): void {

  if (!confirm(`Delete ${category.name}?`)) {
    return;
  }

  this.categoryService.delete(category.id).subscribe({

    next: () => {

      this.loadCategories();
      this.loadStats();

    },

    error: (error) => {

      console.error(error);

    }

  });

}

openEditCategoryDialog(category: Category): void {

  const dialogRef = this.dialog.open(CategoryDialogComponent, {

    width: '650px',

    maxWidth: '95vw',

    disableClose: true,

    autoFocus: false,

    panelClass: 'category-dialog-container',

    data: {

      title: 'Edit Category',

      buttonText: 'Update',

      category

    }

  });

  dialogRef.afterClosed().subscribe(result => {

    if (!result) {

      return;

    }

    this.categoryService
      .update(category.id, result)
      .subscribe({

        next: () => {

          this.loadCategories();

          this.loadStats();

        },

        error: error => {

          console.error('Category update failed', error);

        }

      });

  });

}

  searchText = '';

  get filteredCategories(): Category[] {

    if (!this.searchText.trim()) {

      return this.categories;

    }

    return this.categories.filter(category =>

      category.name
        .toLowerCase()
        .includes(this.searchText.toLowerCase())

      ||

      category.description
        .toLowerCase()
        .includes(this.searchText.toLowerCase())

    );

  }

  openAddCategoryDialog(): void {


const dialogRef =
this.dialog.open(
CategoryDialogComponent,
{

width:'650px',

maxWidth:'95vw',

disableClose:true,

autoFocus:false,

panelClass:'category-dialog-container',

data:{

title:'Add Category',

buttonText:'Create'

}

});



dialogRef.afterClosed()
.subscribe(result=>{


if(result){


this.categoryService
.create(result)
.subscribe({

next:()=>{


this.loadCategories();

this.loadStats();


},

error:(error)=>{


console.error(
'Category creation failed',
error
);


}

});


}


});


}

}