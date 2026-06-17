import { useEffect, useState, type FormEvent } from 'react'
import { getErrorMessage } from '../api/client'
import { addCategory, addIngredient, getCategories, getIngredients } from '../api/recipeApi'
import type { Category, Ingredient } from '../types'

export function LookupsPage() {
  const [categories, setCategories] = useState<Category[]>([])
  const [ingredients, setIngredients] = useState<Ingredient[]>([])
  const [categoryName, setCategoryName] = useState('')
  const [ingredientName, setIngredientName] = useState('')
  const [ingredientAmount, setIngredientAmount] = useState('1')
  const [error, setError] = useState('')
  const [success, setSuccess] = useState('')
  const [isLoading, setIsLoading] = useState(true)

  async function loadData() {
    setIsLoading(true)
    setError('')

    try {
      const [categoriesData, ingredientsData] = await Promise.all([getCategories(), getIngredients()])
      setCategories(categoriesData)
      setIngredients(ingredientsData)
    } catch (err) {
      setError(getErrorMessage(err))
    } finally {
      setIsLoading(false)
    }
  }

  useEffect(() => {
    void loadData()
  }, [])

  async function handleAddCategory(event: FormEvent<HTMLFormElement>) {
    event.preventDefault()
    setError('')
    setSuccess('')

    try {
      const category = await addCategory(categoryName)
      setCategories((current) => [...current, category])
      setCategoryName('')
      setSuccess('הקטגוריה נוספה בהצלחה')
    } catch (err) {
      setError(getErrorMessage(err))
    }
  }

  async function handleAddIngredient(event: FormEvent<HTMLFormElement>) {
    event.preventDefault()
    setError('')
    setSuccess('')

    try {
      const ingredient = await addIngredient({
        name: ingredientName,
        amount: Number(ingredientAmount),
      })
      setIngredients((current) => [...current, ingredient])
      setIngredientName('')
      setIngredientAmount('1')
      setSuccess('הרכיב נוסף בהצלחה')
    } catch (err) {
      setError(getErrorMessage(err))
    }
  }

  return (
    <section className="page-section">
      <div className="section-heading">
        <div>
          <p className="eyebrow">נתוני עזר</p>
          <h2>קטגוריות ורכיבים</h2>
        </div>
      </div>

      {error && <p className="error">{error}</p>}
      {success && <p className="success">{success}</p>}
      {isLoading && <p className="muted">טוען נתונים...</p>}

      <div className="lookup-grid">
        <article className="panel">
          <h3>קטגוריות</h3>
          <form className="inline-form" onSubmit={handleAddCategory}>
            <input
              placeholder="שם קטגוריה"
              value={categoryName}
              onChange={(event) => setCategoryName(event.target.value)}
              required
            />
            <button type="submit">הוספה</button>
          </form>

          <ul className="data-list">
            {categories.map((category) => (
              <li key={category.id}>{category.name}</li>
            ))}
          </ul>
        </article>

        <article className="panel">
          <h3>רכיבים</h3>
          <form className="inline-form ingredient-form" onSubmit={handleAddIngredient}>
            <input
              placeholder="שם רכיב"
              value={ingredientName}
              onChange={(event) => setIngredientName(event.target.value)}
              required
            />
            <input
              type="number"
              min="1"
              placeholder="כמות"
              value={ingredientAmount}
              onChange={(event) => setIngredientAmount(event.target.value)}
              required
            />
            <button type="submit">הוספה</button>
          </form>

          <ul className="data-list">
            {ingredients.map((ingredient) => (
              <li key={ingredient.id}>
                <span>{ingredient.name}</span>
                <span className="badge">{ingredient.amount}</span>
              </li>
            ))}
          </ul>
        </article>
      </div>
    </section>
  )
}
