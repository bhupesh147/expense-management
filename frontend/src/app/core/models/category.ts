export interface Category {

  id: number;

  name: string;

  description: string;

  icon: string;

  expenseCount: number;

}

export interface CreateCategoryRequest {

  name: string;

  description: string;

  icon: string;

}

export interface UpdateCategoryRequest {

  name: string;

  description: string;

  icon: string;

}

export interface CategoryStats {

  totalCategories: number;

  activeCategories: number;

  unusedCategories: number;

}

export interface CategoryStatCard {

  title: string;

  value: number;

  icon: string;

  color: string;

}