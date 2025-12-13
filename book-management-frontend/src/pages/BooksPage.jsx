import { useState, useEffect } from 'react';
import { motion } from 'framer-motion';
import { FiPlus, FiSearch, FiGrid, FiList } from 'react-icons/fi';
import { booksAPI, authorsAPI, publishersAPI } from '../services/api';
import toast from 'react-hot-toast';
import BookCard from '../components/BookCard';
import BookForm from '../components/BookForm';

export default function BooksPage() {
    const [books, setBooks] = useState([]);
    const [authors, setAuthors] = useState([]);
    const [publishers, setPublishers] = useState([]);
    const [loading, setLoading] = useState(true);
    const [searchTerm, setSearchTerm] = useState('');
    const [showForm, setShowForm] = useState(false);
    const [viewMode, setViewMode] = useState('grid');
    const [selectedBook, setSelectedBook] = useState(null);

    useEffect(() => {
        fetchData();
    }, []);

    const fetchData = async () => {
        try {
            const [booksRes, authorsRes, publishersRes] = await Promise.all([
                booksAPI.getAll(),
                authorsAPI.getAll(),
                publishersAPI.getAll()
            ]);
            setBooks(booksRes.data);
            setAuthors(authorsRes.data);
            setPublishers(publishersRes.data);
        } catch (error) {
            toast.error('Failed to load data');
        } finally {
            setLoading(false);
        }
    };

    const handleSave = async () => {
        await fetchData();
        setShowForm(false);
        setSelectedBook(null);
        toast.success('Book saved successfully!');
    };

    const handleDelete = async (id) => {
        if (window.confirm('Are you sure you want to delete this book?')) {
            try {
                await booksAPI.delete(id);
                await fetchData();
                toast.success('Book deleted successfully!');
            } catch (error) {
                toast.error('Failed to delete book');
            }
        }
    };

    const filteredBooks = books.filter(book =>
        book.title.toLowerCase().includes(searchTerm.toLowerCase()) ||
        book.author?.firstName?.toLowerCase().includes(searchTerm.toLowerCase()) ||
        book.author?.lastName?.toLowerCase().includes(searchTerm.toLowerCase())
    );

    return (
        <div className="container mx-auto px-6 py-8">
            {/* Header */}
            <div className="flex flex-col md:flex-row justify-between items-start md:items-center mb-8 space-y-4 md:space-y-0">
                <div>
                    <h1 className="text-4xl font-bold bg-gradient-to-r from-primary-500 to-secondary-500 bg-clip-text text-transparent">
                        Books Collection
                    </h1>
                    <p className="text-gray-600 dark:text-gray-400 mt-2">
                        {books.length} books available
                    </p>
                </div>
                <button onClick={() => setShowForm(true)} className="btn-primary flex items-center space-x-2">
                    <FiPlus />
                    <span>Add New Book</span>
                </button>
            </div>

            {/* Search and View Toggle */}
            <div className="flex flex-col md:flex-row gap-4 mb-8">
                <div className="flex-1 relative">
                    <FiSearch className="absolute left-4 top-1/2 transform -translate-y-1/2 text-gray-400" />
                    <input
                        type="text"
                        placeholder="Search books..."
                        value={searchTerm}
                        onChange={(e) => setSearchTerm(e.target.value)}
                        className="input-field pl-12"
                    />
                </div>
                <div className="flex gap-2">
                    <button
                        onClick={() => setViewMode('grid')}
                        className={`p-3 rounded-lg ${viewMode === 'grid' ? 'bg-primary-500 text-white' : 'bg-gray-200 dark:bg-gray-700'}`}
                    >
                        <FiGrid />
                    </button>
                    <button
                        onClick={() => setViewMode('list')}
                        className={`p-3 rounded-lg ${viewMode === 'list' ? 'bg-primary-500 text-white' : 'bg-gray-200 dark:bg-gray-700'}`}
                    >
                        <FiList />
                    </button>
                </div>
            </div>

            {/* Books Grid/List */}
            {loading ? (
                <div className="flex justify-center items-center h-64">
                    <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-500"></div>
                </div>
            ) : (
                <motion.div
                    className={viewMode === 'grid' ? 'grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6' : 'space-y-4'}
                    initial={{ opacity: 0 }}
                    animate={{ opacity: 1 }}
                >
                    {filteredBooks.map((book) => (
                        <BookCard
                            key={book.id}
                            book={book}
                            onEdit={() => {
                                setSelectedBook(book);
                                setShowForm(true);
                            }}
                            onDelete={() => handleDelete(book.id)}
                            viewMode={viewMode}
                        />
                    ))}
                </motion.div>
            )}

            {filteredBooks.length === 0 && !loading && (
                <div className="text-center py-12">
                    <p className="text-gray-500 text-lg">No books found</p>
                </div>
            )}

            {/* Book Form Modal */}
            {showForm && (
                <BookForm
                    book={selectedBook}
                    authors={authors}
                    publishers={publishers}
                    onClose={() => {
                        setShowForm(false);
                        setSelectedBook(null);
                    }}
                    onSave={handleSave}
                />
            )}
        </div>
    );
}
