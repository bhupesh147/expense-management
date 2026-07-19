import { Injectable, inject } from '@angular/core';

import { MatDialog } from '@angular/material/dialog';

import { Observable } from 'rxjs';

import { ConfirmationDialogComponent }
from '../../shared/components/confirmation-dialog/confirmation-dialog.component';

import { ConfirmationDialogData }
from '../models/confirmation-dialog';

@Injectable({

providedIn:'root'

})

export class ConfirmationDialogService{

private dialog=inject(MatDialog);

open(data:ConfirmationDialogData):Observable<boolean>{

return this.dialog.open(

ConfirmationDialogComponent,

{

width:'420px',

disableClose:true,

data

}

).afterClosed();

}

}