export interface UserDashboardResponse {

  cards: DashboardCard[];

   budgetOverview: BudgetOverview;

  recentExpenses: RecentExpense[];

  categories: CategoryChart[];

  approvalSummary: ApprovalSummary[];

  upcomingBills: UpcomingBill[];

  activities: Activity[];

  monthlyExpenseTrend: MonthlyExpenseTrend[];

}

export interface DashboardCard{

    title:string;

    value:string;

    subtitle:string;

    icon:string;

    color:string;

}

export interface RecentExpense {

  title: string;

  category: string;

  amount: number;

  date: string;

  status: string;

  icon: string;

}

export interface CategoryChart{

    name:string;

    amount:number;

    color:string;

}

export interface ApprovalSummary{

    title:string;

    value:number;

    color:string;

}

export interface UpcomingBill {

  title: string;

  amount: number;

  dueDate: string;

  icon: string;

}

export interface Activity {

  title: string;

  time: string;

  color: string;

}

export interface BudgetOverview {

    totalBudget: number;

    spent: number;

    remaining: number;

    usedPercentage: number;

}

export interface MonthlyExpenseTrend {

    month: string;
    amount: number;

}