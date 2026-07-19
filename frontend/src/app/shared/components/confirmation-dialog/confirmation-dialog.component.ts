import { Component, Inject } from '@angular/core';
import { CommonModule } from '@angular/common';

import {
MAT_DIALOG_DATA,
MatDialogModule,
MatDialogRef
} from '@angular/material/dialog';

import { MatButtonModule } from '@angular/material/button';

import { MatIconModule } from '@angular/material/icon';

import { ConfirmationDialogData }
from '../../../core/models/confirmation-dialog';

@Component({

selector:'app-confirmation-dialog',

standalone:true,

imports:[
CommonModule,
MatDialogModule,
MatButtonModule,
MatIconModule
],

templateUrl:'./confirmation-dialog.component.html',

styleUrl:'./confirmation-dialog.component.scss'

})

export class ConfirmationDialogComponent{

constructor(

public dialogRef:MatDialogRef<ConfirmationDialogComponent>,

@Inject(MAT_DIALOG_DATA)

public data:ConfirmationDialogData

){}

cancel(){

this.dialogRef.close(false);

}

confirm(){

this.dialogRef.close(true);

}

}