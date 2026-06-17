import { Navigate, Route, Routes } from 'react-router-dom'
import { Layout } from './components/Layout'
import { ProtectedRoute } from './components/ProtectedRoute'
import { AddRecipePage } from './pages/AddRecipePage'
import { LoginPage } from './pages/LoginPage'
import { LookupsPage } from './pages/LookupsPage'
import { RecipesPage } from './pages/RecipesPage'
import { RegisterPage } from './pages/RegisterPage'

export function App() {
  return (
    <Routes>
      <Route path="/" element={<Navigate to="/recipes" replace />} />
      <Route path="/login" element={<LoginPage />} />
      <Route path="/register" element={<RegisterPage />} />

      <Route element={<ProtectedRoute />}>
        <Route element={<Layout />}>
          <Route path="/recipes" element={<RecipesPage />} />
          <Route path="/recipes/new" element={<AddRecipePage />} />
          <Route path="/lookups" element={<LookupsPage />} />
        </Route>
      </Route>

      <Route path="*" element={<Navigate to="/recipes" replace />} />
    </Routes>
  )
}
