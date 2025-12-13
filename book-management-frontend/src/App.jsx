import { BrowserRouter, Routes, Route } from 'react-router-dom';
import { Toaster } from 'react-hot-toast';
import Navbar from './components/Navbar';
import Home from './pages/Home';
import BooksPage from './pages/BooksPage';
import AuthorsPage from './pages/AuthorsPage';
import PublishersPage from './pages/PublishersPage';

function App() {
    return (
        <BrowserRouter>
            <div className="min-h-screen">
                <Navbar />
                <Routes>
                    <Route path="/" element={<Home />} />
                    <Route path="/books" element={<BooksPage />} />
                    <Route path="/authors" element={<AuthorsPage />} />
                    <Route path="/publishers" element={<PublishersPage />} />
                </Routes>
                <Toaster
                    position="top-right"
                    toastOptions={{
                        className: 'dark:bg-gray-800 dark:text-white',
                        duration: 3000
                    }}
                />
            </div>
        </BrowserRouter>
    );
}

export default App;
