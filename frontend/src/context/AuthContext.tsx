import { createContext, useContext, useMemo, useState, type ReactNode } from 'react'
import { authToken } from '../api/client'
import { login as loginRequest, register as registerRequest } from '../api/recipeApi'
import type { LoginPayload, RegisterPayload } from '../types'

type AuthContextValue = {
  isAuthenticated: boolean
  login: (payload: LoginPayload) => Promise<void>
  register: (payload: RegisterPayload) => Promise<string>
  logout: () => void
}

const AuthContext = createContext<AuthContextValue | undefined>(undefined)

export function AuthProvider({ children }: { children: ReactNode }) {
  const [token, setToken] = useState(() => authToken.get())

  const value = useMemo<AuthContextValue>(
    () => ({
      isAuthenticated: Boolean(token),
      login: async (payload) => {
        const nextToken = await loginRequest(payload)
        authToken.set(nextToken)
        setToken(nextToken)
      },
      register: (payload) => registerRequest(payload),
      logout: () => {
        authToken.clear()
        setToken(null)
      },
    }),
    [token],
  )

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>
}

export function useAuth() {
  const context = useContext(AuthContext)

  if (!context) {
    throw new Error('useAuth must be used within AuthProvider')
  }

  return context
}
