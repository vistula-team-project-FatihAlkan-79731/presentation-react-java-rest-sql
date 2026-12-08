import { NavLink, Route, Routes } from 'react-router-dom'
import BookListPage from './pages/BookListPage.jsx'
import BookDetailsPage from './pages/BookDetailsPage.jsx'
import BookFormPage from './pages/BookFormPage.jsx'
import CategoriesPage from './pages/CategoriesPage.jsx'
import StatsPage from './pages/StatsPage.jsx'
import NotFoundPage from './pages/NotFoundPage.jsx'

export default function App() {
  return (
    <div className="app">
      <header className="topbar">
        <NavLink to="/" className="brand">Bookshelf</NavLink>
        <nav>
          <NavLink to="/" end>Books</NavLink>
          <NavLink to="/books/new">Add book</NavLink>
          <NavLink to="/categories">Categories</NavLink>
          <NavLink to="/stats">Statistics</NavLink>
        </nav>
      </header>

      <main className="content">
        <Routes>
          <Route path="/" element={<BookListPage />} />
          <Route path="/books" element={<BookListPage />} />
          <Route path="/books/new" element={<BookFormPage />} />
          <Route path="/books/:id" element={<BookDetailsPage />} />
          <Route path="/books/:id/edit" element={<BookFormPage />} />
          <Route path="/categories" element={<CategoriesPage />} />
          <Route path="/stats" element={<StatsPage />} />
          <Route path="*" element={<NotFoundPage />} />
        </Routes>
      </main>

      <footer className="footer">
        React + Java REST + SQL &middot; Fatih Alkan (79731) &middot; Helin Agze Gulec (79879)
      </footer>
    </div>
  )
}
