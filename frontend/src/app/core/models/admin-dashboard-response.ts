export interface AdminDashboardResponse {

  cards: DashboardCard[];

  pendingApprovals: number;

  recentRequests: RecentRequest[];

  approvalSummary: ApprovalSummary[];

  monthlyExpenseTrend: MonthlyExpense[];

  categories: CategoryChart[];

  recentUsers: RecentUser[];

  latestRequests: LatestRequest[];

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

export interface RecentUser {

  name: string;

  role: string;

  joined: string;

}

export interface LatestRequest {

  employee: string;

  category: string;

  amount: number;

}


