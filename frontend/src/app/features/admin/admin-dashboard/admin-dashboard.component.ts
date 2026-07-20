import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';

import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { BaseChartDirective } from 'ng2-charts';

import { ChartConfiguration } from 'chart.js';
import { DashboardService } from '../../../core/services/dashboard.service';
import {
  AdminDashboardResponse,
  ApprovalSummary,
  CategoryChart,
  DashboardCard,
  LatestRequest,
  MonthlyExpense,
  RecentRequest,
  RecentUser,
} from '../../../core/models/admin-dashboard-response';


@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    MatButtonModule,
    MatIconModule,
    BaseChartDirective
  ],
  templateUrl: './admin-dashboard.component.html',
  styleUrls: ['./admin-dashboard.component.scss']
})
export class AdminDashboardComponent implements OnInit {

  constructor(private dashboardService: DashboardService) { }

  
  today = new Date();
  pendingApprovals = 0;
  cards: DashboardCard[] = [];
  recentRequests: RecentRequest[] = [];
  approvalSummary: ApprovalSummary[] = [];
  recentUsers: RecentUser[] = [];
  latestRequests: LatestRequest[] = [];

  expenseTrendData: ChartConfiguration<'line'>['data'] = {

    labels: [],

    datasets: []

};
  categoryChartData: ChartConfiguration<'doughnut'>['data'] = {

    labels: [],

    datasets: []

};

  ngOnInit(): void {

    this.loadDashboard();

}

private loadDashboard(): void {

    this.dashboardService
        .getAdminDashboard()
        .subscribe({

            next: dashboard => {

                this.pendingApprovals =
                    dashboard.pendingApprovals;

                this.cards =
                    dashboard.cards;

                this.recentRequests =
                    dashboard.recentRequests;

                this.buildStatusChart(
                    dashboard.approvalSummary
                );

              this.buildExpenseTrend(
                   dashboard.monthlyExpenseTrend
              );

              this.buildCategoryChart(
                 dashboard.categories
             );
             this.recentUsers = dashboard.recentUsers;

             this.latestRequests = dashboard.latestRequests;    

            },

            error: error => {

                console.error(error);

            }

        });

}

statusChartData: ChartConfiguration<'doughnut'>['data'] = {

    labels: [],

    datasets: []

};

private buildStatusChart(

    summary: ApprovalSummary[]

): void {

    this.statusChartData = {

        labels:

            summary.map(s => s.title),

        datasets: [

            {

                data:

                    summary.map(s => s.value)

            }

        ]

    };

}

private buildExpenseTrend(
    trend: MonthlyExpense[]
): void {

    this.expenseTrendData = {

        labels:
            trend.map(t => t.month),

        datasets: [

            {

                label: 'Expense',

                data:
                    trend.map(t => t.amount),

                fill: true,

                tension: .4

            }

        ]

    };

}

private buildCategoryChart(
    categories: CategoryChart[]
): void {

    this.categoryChartData = {

        labels:
            categories.map(c => c.name),

        datasets: [

            {

                data:
                    categories.map(c => c.amount)

            }

        ]

    };

}

doughnutOptions: ChartConfiguration<'doughnut'>['options']={

responsive:true,

maintainAspectRatio:false,

plugins:{

legend:{

position:'bottom'

}

}

};

lineChartOptions: ChartConfiguration<'line'>['options'] = {

responsive:true,

maintainAspectRatio:false,

plugins:{

legend:{

display:false

}

}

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

  getGreeting(): string {

    const hour = new Date().getHours();

    if (hour < 12) {
      return 'Good Morning';
    }

    if (hour < 17) {
      return 'Good Afternoon';
    }

    return 'Good Evening';

  }

}