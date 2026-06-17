export type RecipeLevel = 'קל' | 'בינוני' | 'קשה'

export type LoginPayload = {
  email: string
  password: string
}

export type RegisterPayload = LoginPayload & {
  name: string
}

export type Category = {
  id: number
  name: string
}

export type Ingredient = {
  id: number
  name: string
  amount: number
}

export type Recipe = {
  id: number
  name: string
  categoryId: number
  description: string
  level: RecipeLevel
  arrImage?: string | number[]
}

export type NewRecipe = {
  name: string
  categoryId: number
  description: string
  level: RecipeLevel
}
