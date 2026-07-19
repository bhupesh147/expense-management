

export interface CategorySummary {

  category: string;

  percentage: number;

}

export interface DashboardCard {

  title: string;

  value: string;

  subtitle: string;

  icon: string;

  color: string;

}


export interface DashboardSummary {

  totalExpense:number;

  totalIncome:number;

  balance:number;

  categoryCount:number;

  monthlyExpense:number[];

  categorySummary:CategoryChart[];

  recentExpenses:RecentExpense[];

}

export interface CategoryChart{

  category:string;

  amount:number;

}



export interface ExpenseCategory {

  name: string;

  amount: number;

  percentage: number;

}

export interface RecentExpense {

  title: string;

  category: string;

  amount: number;

  date: string;

  status: 'APPROVED' | 'PENDING' | 'REJECTED';

  icon: string;

}