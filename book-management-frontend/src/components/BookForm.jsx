import { useState, useEffect } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { FiX } from 'react-icons/fi';
import { booksAPI } from '../services/api';
import toast from 'react-hot-toast';

export default function BookForm({ book, authors, publishers, onClose, onSave }) {
    const [formData, setFormData] = useState({
        title: '',
        isbn: '',
        price: '',
        quantity: '',
        category: '',
        publicationYear: '',
        description: '',
        authorId: '',
        publisherId: ''
    });

    useEffect(() => {
        if (book) {
            setFormData({
                title: book.title || '',
                isbn: book.isbn || '',
                price: book.price || '',
                quantity: book.quantity || '',
                category: book.category || '',
                publicationYear: book.publicationYear || '',
                description: book.description || '',
                authorId: book.author?.id || '',
                publisherId: book.publisher?.id || ''
            });
        }
    }, [book]);

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const data = {
                ...formData,
                price: parseFloat(formData.price),
                quantity: parseInt(formData.quantity),
                publicationYear: formData.publicationYear ? parseInt(formData.publicationYear) : null,
                authorId: parseInt(formData.authorId),
                publisherId: parseInt(formData.publisherId)
            };

            if (book?.id) {
                await booksAPI.update(book.id, data);
            } else {
                await booksAPI.create(data);
            }
            onSave();
        } catch (error) {
            toast.error(error.response?.data || 'Failed to save book');
        }
    };

    return (
        <AnimatePresence>
            <motion.div
                className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50 p-4"
                initial={{ opacity: 0 }}
                animate={{ opacity: 1 }}
                exit={{ opacity: 0 }}
                onClick={onClose}
            >
                <motion.div
                    className="card max-w-2xl w-full max-h-[90vh] overflow-y-auto"
                    initial={{ scale: 0.9, y: 20 }}
                    animate={{ scale: 1, y: 0 }}
                    exit={{ scale: 0.9, y: 20 }}
                    onClick={(e) => e.stopPropagation()}
                >
                    <div className="flex justify-between items-center mb-6">
                        <h2 className="text-2xl font-bold">{book ? 'Edit Book' : 'Add New Book'}</h2>
                        <button onClick={onClose} className="p-2 hover:bg-gray-100 dark:hover:bg-gray-700 rounded-lg">
                            <FiX className="text-xl" />
                        </button>
                    </div>

                    <form onSubmit={handleSubmit} className="space-y-4">
                        <div>
                            <label className="block text-sm font-medium mb-2">Title *</label>
                            <input
                                type="text"
                                required
                                value={formData.title}
                                onChange={(e) => setFormData({ ...formData, title: e.target.value })}
                                className="input-field"
                                placeholder="Enter book title"
                            />
                        </div>

                        <div className="grid grid-cols-2 gap-4">
                            <div>
                                <label className="block text-sm font-medium mb-2">ISBN *</label>
                                <input
                                    type="text"
                                    required
                                    value={formData.isbn}
                                    onChange={(e) => setFormData({ ...formData, isbn: e.target.value })}
                                    className="input-field"
                                    placeholder="978-XXXXXXXXX"
                                />
                            </div>
                            <div>
                                <label className="block text-sm font-medium mb-2">Category *</label>
                                <input
                                    type="text"
                                    required
                                    value={formData.category}
                                    onChange={(e) => setFormData({ ...formData, category: e.target.value })}
                                    className="input-field"
                                    placeholder="Fiction, Science, etc."
                                />
                            </div>
                        </div>

                        <div className="grid grid-cols-3 gap-4">
                            <div>
                                <label className="block text-sm font-medium mb-2">Price *</label>
                                <input
                                    type="number"
                                    step="0.01"
                                    required
                                    value={formData.price}
                                    onChange={(e) => setFormData({ ...formData, price: e.target.value })}
                                    className="input-field"
                                    placeholder="19.99"
                                />
                            </div>
                            <div>
                                <label className="block text-sm font-medium mb-2">Quantity *</label>
                                <input
                                    type="number"
                                    required
                                    value={formData.quantity}
                                    onChange={(e) => setFormData({ ...formData, quantity: e.target.value })}
                                    className="input-field"
                                    placeholder="10"
                                />
                            </div>
                            <div>
                                <label className="block text-sm font-medium mb-2">Year</label>
                                <input
                                    type="number"
                                    value={formData.publicationYear}
                                    onChange={(e) => setFormData({ ...formData, publicationYear: e.target.value })}
                                    className="input-field"
                                    placeholder="2024"
                                />
                            </div>
                        </div>

                        <div className="grid grid-cols-2 gap-4">
                            <div>
                                <label className="block text-sm font-medium mb-2">Author *</label>
                                <select
                                    required
                                    value={formData.authorId}
                                    onChange={(e) => setFormData({ ...formData, authorId: e.target.value })}
                                    className="input-field"
                                >
                                    <option value="">Select author</option>
                                    {authors.map(author => (
                                        <option key={author.id} value={author.id}>
                                            {author.firstName} {author.lastName}
                                        </option>
                                    ))}
                                </select>
                            </div>
                            <div>
                                <label className="block text-sm font-medium mb-2">Publisher *</label>
                                <select
                                    required
                                    value={formData.publisherId}
                                    onChange={(e) => setFormData({ ...formData, publisherId: e.target.value })}
                                    className="input-field"
                                >
                                    <option value="">Select publisher</option>
                                    {publishers.map(publisher => (
                                        <option key={publisher.id} value={publisher.id}>
                                            {publisher.name}
                                        </option>
                                    ))}
                                </select>
                            </div>
                        </div>

                        <div>
                            <label className="block text-sm font-medium mb-2">Description</label>
                            <textarea
                                rows={4}
                                value={formData.description}
                                onChange={(e) => setFormData({ ...formData, description: e.target.value })}
                                className="input-field"
                                placeholder="Enter book description..."
                            />
                        </div>

                        <div className="flex gap-4 pt-4">
                            <button type="submit" className="btn-primary flex-1">
                                {book ? 'Update Book' : 'Add Book'}
                            </button>
                            <button type="button" onClick={onClose} className="btn-secondary flex-1">
                                Cancel
                            </button>
                        </div>
                    </form>
                </motion.div>
            </motion.div>
        </AnimatePresence>
    );
}
