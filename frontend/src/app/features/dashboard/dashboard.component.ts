import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';

import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressBarModule } from '@angular/material/progress-bar';

import { BaseChartDirective } from 'ng2-charts';

import {
  ChartConfiguration,
} from 'chart.js';
import { DashboardService } from '../../core/services/dashboard.service';
import { Activity, ApprovalSummary, BudgetOverview, CategoryChart, DashboardCard, RecentExpense, UpcomingBill, UserDashboardResponse } from '../../core/models/user-dashboard/user-dashboard-response';
import { AIService } from '../../core/services/ai.service';
import { ExpenseSummaryResponse } from '../../core/models/ai/expense-summary-response';
import { AddExpenseComponent } from '../expense/add-expense/add-expense.component';
import { MatDialog } from '@angular/material/dialog';



@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    MatButtonModule,
    MatIconModule,
    BaseChartDirective,
    MatProgressBarModule
  ],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.scss'
})
export class DashboardComponent implements OnInit {

  constructor(private dashboardService: DashboardService,
              private aiService: AIService,
              private dialog: MatDialog){}

today = new Date();

aiLoading = false;

aiSummary?: ExpenseSummaryResponse;

cards: DashboardCard[] = [];

budgetOverview!: BudgetOverview;

recentExpenses: RecentExpense[] = [];

approvalSummary: ApprovalSummary[] = [];

categories: CategoryChart[] = [];

activities: Activity[] = [];

upcomingBills: UpcomingBill[] = [];

categorySummary: CategoryChart[] = [];

expenseTrendData: ChartConfiguration<'line'>['data'] = {
  labels: [],
  datasets: []
};

categoryChartData: ChartConfiguration<'doughnut'>['data'] = {
  labels: [],
  datasets: []
};

doughnutChartData: ChartConfiguration<'doughnut'>['data'] = {
  labels: [],
  datasets: []
};

lineOptions: ChartConfiguration<'line'>['options'] = {
  responsive: true,
  maintainAspectRatio: false,
  plugins: {
    legend: {
      display: false
    }
  }
};

doughnutOptions: ChartConfiguration<'doughnut'>['options'] = {
  responsive: true,
  maintainAspectRatio: false,
  plugins: {
    legend: {
      position: 'bottom'
    }
  }
};

ngOnInit(): void {

    this.loadDashboard();


}

private loadDashboard(): void {

    this.dashboardService
        .getUserDashboard()
        .subscribe({

            next: dashboard => {

                this.cards = dashboard.cards;

                this.budgetOverview = dashboard.budgetOverview;

                this.recentExpenses =
                    dashboard.recentExpenses;

                this.categories =
                    dashboard.categories;

                this.approvalSummary =
                    dashboard.approvalSummary;

                this.activities =
                    dashboard.activities;

                this.upcomingBills =
                    dashboard.upcomingBills;

                this.buildCharts(dashboard);

            },

            error: error => {

                console.error(error);

            }

        });

}

private buildCharts(
    dashboard: UserDashboardResponse
): void {

   this.expenseTrendData = {
  labels: dashboard.monthlyExpenseTrend.map(t => t.month),
  datasets: [
    {
      label: 'Expense',
      data: dashboard.monthlyExpenseTrend.map(t => t.amount),
      fill: true,
      tension: .4
    }
  ]
};



const categoryColors = dashboard.categories.map(c => c.color);

this.categoryChartData = {
  labels: dashboard.categories.map(c => c.name),
  datasets: [
    {
      data: dashboard.categories.map(c => c.amount),
      backgroundColor: categoryColors,
      hoverBackgroundColor: categoryColors
    }
  ]
};



    this.doughnutChartData = {

        labels:
            dashboard.approvalSummary.map(a => a.title),

        datasets: [

            {

                data:
                    dashboard.approvalSummary.map(a => a.value)

            }

        ]

    };

}

  getGreeting(): string {

    const hour = new Date().getHours();

    if (hour < 12) return 'Good Morning';

    if (hour < 17) return 'Good Afternoon';

    return 'Good Evening';

  }

  addExpense() {

     const dialogRef = this.dialog.open(AddExpenseComponent, {

    width: '700px',

    disableClose: true,

    autoFocus: false

  });

  }

generateAiSummary(): void {

  this.aiLoading = true;

  this.aiService.getExpenseSummary().subscribe({

    next: response => {

      this.aiSummary = response;

      this.aiLoading = false;

    },

    error: error => {

      console.error(error);

      this.aiLoading = false;

    }

  });

}

}