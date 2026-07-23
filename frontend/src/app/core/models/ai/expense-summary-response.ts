export interface ExpenseSummaryResponse {

  overallSummary: string;

  highestSpendingCategory: string;

  spendingPattern: string;

  recommendations: string[];

  spendingScore: number;

}