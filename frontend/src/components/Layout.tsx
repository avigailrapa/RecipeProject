import { NavLink, Outlet, useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export function Layout() {
  const { logout } = useAuth()
  const navigate = useNavigate()

  function handleLogout() {
    logout()
    navigate('/login')
  }

  return (
    <div className="app-shell">
      <header className="topbar">
        <div className="brand">
          <div className="brand-mark">R</div>
          <div>
            <p className="eyebrow">מבשלים ואופים</p>
            <h1>ספר המתכונים שלי</h1>
          </div>
        </div>

        <nav className="nav-links" aria-label="ניווט ראשי">
          <NavLink to="/recipes">מתכונים</NavLink>
          <NavLink to="/recipes/new">הוספת מתכון</NavLink>
          <NavLink to="/lookups">קטגוריות ורכיבים</NavLink>
          <button type="button" className="link-button" onClick={handleLogout}>
            התנתקות
          </button>
        </nav>
      </header>

      <main>
        <Outlet />
      </main>
    </div>
  )
}
