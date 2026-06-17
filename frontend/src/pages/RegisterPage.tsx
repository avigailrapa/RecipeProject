import { useState, type FormEvent } from 'react'
import { Link, Navigate, useNavigate } from 'react-router-dom'
import { getErrorMessage } from '../api/client'
import { useAuth } from '../context/AuthContext'

export function RegisterPage() {
  const { isAuthenticated, register } = useAuth()
  const navigate = useNavigate()
  const [name, setName] = useState('')
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [message, setMessage] = useState('')
  const [error, setError] = useState('')
  const [isSubmitting, setIsSubmitting] = useState(false)

  if (isAuthenticated) {
    return <Navigate to="/recipes" replace />
  }

  async function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault()
    setMessage('')
    setError('')
    setIsSubmitting(true)

    try {
      const responseMessage = await register({ name, email, password })
      setMessage(responseMessage)
      setTimeout(() => navigate('/login'), 800)
    } catch (err) {
      setError(getErrorMessage(err))
    } finally {
      setIsSubmitting(false)
    }
  }

  return (
    <section className="auth-card">
      <p className="eyebrow">משתמש חדש</p>
      <h1>הרשמה</h1>
      <p className="muted">צרי חשבון חדש כדי להתחיל לנהל מתכונים.</p>

      <form className="form" onSubmit={handleSubmit}>
        <label>
          שם
          <input value={name} onChange={(event) => setName(event.target.value)} required />
        </label>

        <label>
          אימייל
          <input
            type="email"
            value={email}
            onChange={(event) => setEmail(event.target.value)}
            required
          />
        </label>

        <label>
          סיסמה
          <input
            type="password"
            value={password}
            onChange={(event) => setPassword(event.target.value)}
            required
          />
        </label>

        {message && <p className="success">{message}</p>}
        {error && <p className="error">{error}</p>}

        <button type="submit" disabled={isSubmitting}>
          {isSubmitting ? 'נרשמת...' : 'הרשמה'}
        </button>
      </form>

      <p className="auth-switch">
        כבר יש לך חשבון? <Link to="/login">להתחברות</Link>
      </p>
    </section>
  )
}
