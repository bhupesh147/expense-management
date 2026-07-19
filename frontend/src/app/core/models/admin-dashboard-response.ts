export interface AdminDashboardResponse {

  cards: DashboardCard[];

  pendingApprovals: number;

  recentRequests: RecentRequest[];

  approvalSummary: ApprovalSummary[];

  monthlyExpenseTrend: MonthlyExpense[];

  categories: CategoryChart[];

  userGrowth: UserGrowth[];

}

export interface DashboardCard {

  title: string;

  value: string;

  subtitle: string;

  icon: string;

  color: string;

}

export interface RecentRequest {

  employee: string;

  category: string;

  amount: number;

  status: string;

}

export interface ApprovalSummary {

  title: string;

  value: number;

}

export interface CategoryChart {

  name: string;

  amount: number;

  color: string;

}

export interface MonthlyExpense {

  month: string;

  amount: number;

}

export interface UserGrowth {

    month: string;

    users: number;

}