import { apiClient } from './client'
import type { Category, Ingredient, LoginPayload, NewRecipe, Recipe, RegisterPayload } from '../types'

export async function login(payload: LoginPayload) {
  const response = await apiClient.post<string>('/api/auth/authenticate', payload)
  return response.data
}

export async function register(payload: RegisterPayload) {
  const response = await apiClient.post<string>('/api/auth/register', payload)
  return response.data
}

export async function getRecipes() {
  const response = await apiClient.get<Recipe[]>('/api/recipe/getALLDto')
  return response.data
}

export async function addRecipe(recipe: NewRecipe, file: File) {
  const formData = new FormData()
  formData.append('file', file)
  formData.append('recipe', new Blob([JSON.stringify(recipe)], { type: 'application/json' }))

  const response = await apiClient.post<Recipe>('/api/recipe/postDto', formData)
  return response.data
}

export async function getCategories() {
  const response = await apiClient.get<Category[]>('/api/category/getDto')
  return response.data
}

export async function addCategory(name: string) {
  const response = await apiClient.post<Category>('/api/category/addDto', { name })
  return response.data
}

export async function getIngredients() {
  const response = await apiClient.get<Ingredient[]>('/api/ingredients/getDto')
  return response.data
}

export async function addIngredient(payload: Pick<Ingredient, 'name' | 'amount'>) {
  const response = await apiClient.post<Ingredient>('/api/ingredients/addDto', payload)
  return response.data
}
