import { useState, useEffect } from 'react';
import { motion } from 'framer-motion';
import { FiPlus, FiSearch, FiBook } from 'react-icons/fi';
import { authorsAPI, booksAPI } from '../services/api';
import toast from 'react-hot-toast';
import AuthorCard from '../components/AuthorCard';
import AuthorForm from '../components/AuthorForm';

export default function AuthorsPage() {
    const [authors, setAuthors] = useState([]);
    const [loading, setLoading] = useState(true);
    const [searchTerm, setSearchTerm] = useState('');
    const [showForm, setShowForm] = useState(false);
    const [selectedAuthor, setSelectedAuthor] = useState(null);

    useEffect(() => {
        fetchAuthors();
    }, []);

    const fetchAuthors = async () => {
        try {
            const response = await authorsAPI.getAll();
            setAuthors(response.data);
        } catch (error) {
            toast.error('Failed to load authors');
        } finally {
            setLoading(false);
        }
    };

    const handleSave = async () => {
        await fetchAuthors();
        setShowForm(false);
        setSelectedAuthor(null);
        toast.success('Author saved successfully!');
    };

    const handleDelete = async (id) => {
        if (window.confirm('Are you sure you want to delete this author?')) {
            try {
                await authorsAPI.delete(id);
                await fetchAuthors();
                toast.success('Author deleted successfully!');
            } catch (error) {
                toast.error('Failed to delete author');
            }
        }
    };

    const filteredAuthors = authors.filter(author =>
        `${author.firstName} ${author.lastName}`.toLowerCase().includes(searchTerm.toLowerCase()) ||
        author.nationality?.toLowerCase().includes(searchTerm.toLowerCase())
    );

    return (
        <div className="container mx-auto px-6 py-8">
            <div className="flex flex-col md:flex-row justify-between items-start md:items-center mb-8 space-y-4 md:space-y-0">
                <div>
                    <h1 className="text-4xl font-bold bg-gradient-to-r from-purple-500 to-pink-500 bg-clip-text text-transparent">
                        Authors
                    </h1>
                    <p className="text-gray-600 dark:text-gray-400 mt-2">
                        {authors.length} authors in the collection
                    </p>
                </div>
                <button onClick={() => setShowForm(true)} className="btn-primary flex items-center space-x-2">
                    <FiPlus />
                    <span>Add New Author</span>
                </button>
            </div>

            <div className="mb-8">
                <div className="relative">
                    <FiSearch className="absolute left-4 top-1/2 transform -translate-y-1/2 text-gray-400" />
                    <input
                        type="text"
                        placeholder="Search authors..."
                        value={searchTerm}
                        onChange={(e) => setSearchTerm(e.target.value)}
                        className="input-field pl-12"
                    />
                </div>
            </div>

            {loading ? (
                <div className="flex justify-center items-center h-64">
                    <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-purple-500"></div>
                </div>
            ) : (
                <motion.div
                    className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6"
                    initial={{ opacity: 0 }}
                    animate={{ opacity: 1 }}
                >
                    {filteredAuthors.map((author) => (
                        <AuthorCard
                            key={author.id}
                            author={author}
                            onEdit={() => {
                                setSelectedAuthor(author);
                                setShowForm(true);
                            }}
                            onDelete={() => handleDelete(author.id)}
                        />
                    ))}
                </motion.div>
            )}

            {filteredAuthors.length === 0 && !loading && (
                <div className="text-center py-12">
                    <p className="text-gray-500 text-lg">No authors found</p>
                </div>
            )}

            {showForm && (
                <AuthorForm
                    author={selectedAuthor}
                    onClose={() => {
                        setShowForm(false);
                        setSelectedAuthor(null);
                    }}
                    onSave={handleSave}
                />
            )}
        </div>
    );
}
