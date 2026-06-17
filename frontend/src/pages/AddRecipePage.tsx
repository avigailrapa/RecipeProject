import { useEffect, useState, type FormEvent } from 'react'
import { useNavigate } from 'react-router-dom'
import { getErrorMessage } from '../api/client'
import { addRecipe, getCategories } from '../api/recipeApi'
import type { Category, RecipeLevel } from '../types'

const levels: RecipeLevel[] = ['קל', 'בינוני', 'קשה']

export function AddRecipePage() {
  const navigate = useNavigate()
  const [categories, setCategories] = useState<Category[]>([])
  const [name, setName] = useState('')
  const [description, setDescription] = useState('')
  const [level, setLevel] = useState<RecipeLevel>('קל')
  const [categoryId, setCategoryId] = useState('')
  const [file, setFile] = useState<File | null>(null)
  const [error, setError] = useState('')
  const [isSubmitting, setIsSubmitting] = useState(false)

  useEffect(() => {
    async function loadCategories() {
      try {
        const data = await getCategories()
        setCategories(data)

        if (data[0]) {
          setCategoryId(String(data[0].id))
        }
      } catch (err) {
        setError(getErrorMessage(err))
      }
    }

    void loadCategories()
  }, [])

  async function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault()
    setError('')

    if (!file) {
      setError('יש לבחור תמונה למתכון')
      return
    }

    if (!categoryId) {
      setError('יש לבחור קטגוריה')
      return
    }

    setIsSubmitting(true)

    try {
      await addRecipe(
        {
          name,
          description,
          level,
          categoryId: Number(categoryId),
        },
        file,
      )
      navigate('/recipes')
    } catch (err) {
      setError(getErrorMessage(err))
    } finally {
      setIsSubmitting(false)
    }
  }

  return (
    <section className="page-section narrow">
      <div className="section-heading">
        <div>
          <p className="eyebrow">מתכון חדש</p>
          <h2>הוספת מתכון</h2>
        </div>
      </div>

      <form className="form card-form" onSubmit={handleSubmit}>
        <label>
          שם המתכון
          <input value={name} onChange={(event) => setName(event.target.value)} required />
        </label>

        <label>
          תיאור
          <textarea
            value={description}
            onChange={(event) => setDescription(event.target.value)}
            rows={5}
            required
          />
        </label>

        <div className="form-row">
          <label>
            קטגוריה
            <select
              value={categoryId}
              onChange={(event) => setCategoryId(event.target.value)}
              required
            >
              {categories.map((category) => (
                <option key={category.id} value={category.id}>
                  {category.name}
                </option>
              ))}
            </select>
          </label>

          <label>
            רמת קושי
            <select value={level} onChange={(event) => setLevel(event.target.value as RecipeLevel)}>
              {levels.map((item) => (
                <option key={item} value={item}>
                  {item}
                </option>
              ))}
            </select>
          </label>
        </div>

        <label>
          תמונה
          <input
            type="file"
            accept="image/*"
            onChange={(event) => setFile(event.target.files?.[0] ?? null)}
            required
          />
        </label>

        {error && <p className="error">{error}</p>}

        <button type="submit" disabled={isSubmitting}>
          {isSubmitting ? 'שומרת...' : 'שמירת מתכון'}
        </button>
      </form>
    </section>
  )
}
