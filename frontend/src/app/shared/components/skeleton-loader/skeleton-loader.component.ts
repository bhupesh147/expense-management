import { Component, Input, OnChanges } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({

  selector: 'app-skeleton-loader',

  standalone: true,

  imports: [CommonModule],

  templateUrl: './skeleton-loader.component.html',

  styleUrl: './skeleton-loader.component.scss'

})

export class SkeletonLoaderComponent implements OnChanges {

  @Input() rows = 5;

  placeholders:number[]=[];

  ngOnChanges(): void {

    this.placeholders = Array(this.rows).fill(0);

  }

}