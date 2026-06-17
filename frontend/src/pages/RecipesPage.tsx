import { useEffect, useMemo, useState } from 'react'
import { Link } from 'react-router-dom'
import { getErrorMessage } from '../api/client'
import { getCategories, getRecipes } from '../api/recipeApi'
import type { Category, Recipe } from '../types'

export function RecipesPage() {
  const [recipes, setRecipes] = useState<Recipe[]>([])
  const [categories, setCategories] = useState<Category[]>([])
  const [error, setError] = useState('')
  const [isLoading, setIsLoading] = useState(true)
  const [search, setSearch] = useState('')
  const [selectedCategoryId, setSelectedCategoryId] = useState<number | null>(null)

  const categoriesById = useMemo(
    () => new Map(categories.map((category) => [category.id, category.name])),
    [categories],
  )

  const filteredRecipes = useMemo(() => {
    const normalizedSearch = search.trim().toLowerCase()

    return recipes.filter((recipe) => {
      const matchesCategory =
        selectedCategoryId === null || recipe.categoryId === selectedCategoryId
      const matchesSearch =
        !normalizedSearch ||
        recipe.name.toLowerCase().includes(normalizedSearch) ||
        recipe.description.toLowerCase().includes(normalizedSearch)

      return matchesCategory && matchesSearch
    })
  }, [recipes, search, selectedCategoryId])

  useEffect(() => {
    async function loadData() {
      setIsLoading(true)
      setError('')

      try {
        const [recipesData, categoriesData] = await Promise.all([getRecipes(), getCategories()])
        setRecipes(recipesData)
        setCategories(categoriesData)
      } catch (err) {
        setError(getErrorMessage(err))
      } finally {
        setIsLoading(false)
      }
    }

    void loadData()
  }, [])

  return (
    <section className="page-section">
      <div className="section-heading">
        <div>
          <p className="eyebrow">כל המתכונים</p>
          <h2>מתכונים שמורים</h2>
          <p className="section-subtitle">חפשי מתכון לפי שם, תיאור או קטגוריה.</p>
        </div>
        <Link className="button-link" to="/recipes/new">
          הוספת מתכון
        </Link>
      </div>

      <div className="recipe-tools">
        <label className="search-box">
          <span>חיפוש חדש</span>
          <input
            value={search}
            onChange={(event) => setSearch(event.target.value)}
            placeholder="מה מתחשק לבשל היום?"
          />
        </label>

        <div className="category-strip" aria-label="קטגוריות מתכונים">
          <button
            type="button"
            className={selectedCategoryId === null ? 'chip active' : 'chip'}
            onClick={() => setSelectedCategoryId(null)}
          >
            הכל
          </button>
          {categories.map((category) => (
            <button
              type="button"
              className={selectedCategoryId === category.id ? 'chip active' : 'chip'}
              key={category.id}
              onClick={() => setSelectedCategoryId(category.id)}
            >
              {category.name}
            </button>
          ))}
        </div>
      </div>

      {isLoading && <p className="muted">טוען מתכונים...</p>}
      {error && <p className="error">{error}</p>}

      {!isLoading && !error && filteredRecipes.length === 0 && (
        <div className="empty-state">
          <h3>לא נמצאו מתכונים</h3>
          <p>אפשר לשנות חיפוש או להוסיף מתכון חדש.</p>
        </div>
      )}

      <div className="recipe-grid">
        {filteredRecipes.map((recipe) => (
          <article className="recipe-card" key={recipe.id}>
            <div className="recipe-image" aria-hidden="true">
              {recipe.name.slice(0, 1)}
            </div>
            <div className="recipe-content">
              <div className="recipe-meta">
                <span>{categoriesById.get(recipe.categoryId) ?? 'ללא קטגוריה'}</span>
                <span>{recipe.level}</span>
              </div>
              <h3>{recipe.name}</h3>
              <p>{recipe.description}</p>
            </div>
          </article>
        ))}
      </div>
    </section>
  )
}
