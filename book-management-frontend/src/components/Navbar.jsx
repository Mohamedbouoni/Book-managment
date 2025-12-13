import { Link } from 'react-router-dom';
import {
    FiBook, FiUsers, FiBookOpen, FiTag, FiStar, FiList, FiMoon

    , FiSun
} from 'react-icons/fi';
import { useState, useEffect } from 'react';

export default function Navbar() {
    const [darkMode, setDarkMode] = useState(false);

    useEffect(() => {
        if (darkMode) {
            document.documentElement.classList.add('dark');
        } else {
            document.documentElement.classList.remove('dark');
        }
    }, [darkMode]);

    return (
        <nav className="bg-white dark:bg-gray-800 shadow-lg">
            <div className="container mx-auto px-6 py-4">
                <div className="flex items-center justify-between">
                    <Link to="/" className="flex items-center space-x-2">
                        <FiBook className="text-3xl text-primary-500" />
                        <span className="text-2xl font-bold bg-gradient-to-r from-primary-500 to-secondary-500 bg-clip-text text-transparent">
                            BookHub
                        </span>
                    </Link>

                    <div className="hidden md:flex items-center space-x-8">
                        <Link to="/books" className="flex items-center space-x-2 hover:text-primary-500 transition-colors">
                            <FiBookOpen />
                            <span>Books</span>
                        </Link>
                        <Link to="/authors" className="flex items-center space-x-2 hover:text-primary-500 transition-colors">
                            <FiUsers />
                            <span>Authors</span>
                        </Link>
                        <Link to="/publishers" className="flex items-center space-x-2 hover:text-primary-500 transition-colors">
                            <FiBookOpen />
                            <span>Publishers</span>
                        </Link>
                        <Link to="/tags" className="flex items-center space-x-2 hover:text-primary-500 transition-colors">
                            <FiTag />
                            <span>Tags</span>
                        </Link>
                        <Link to="/reviews" className="flex items-center space-x-2 hover:text-primary-500 transition-colors">
                            <FiStar />
                            <span>Reviews</span>
                        </Link>
                        <Link to="/reading-lists" className="flex items-center space-x-2 hover:text-primary-500 transition-colors">
                            <FiList />
                            <span>Lists</span>
                        </Link>
                    </div>

                    <button
                        onClick={() => setDarkMode(!darkMode)}
                        className="p-2 rounded-lg bg-gray-200 dark:bg-gray-700 hover:bg-gray-300 dark:hover:bg-gray-600 transition-colors"
                    >
                        {darkMode ? <FiSun className="text-xl" /> : <FiMoon className="text-xl" />}
                    </button>
                </div>
            </div>
        </nav>
    );
}
