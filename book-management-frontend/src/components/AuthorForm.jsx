import { useState, useEffect } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { FiX } from 'react-icons/fi';
import { authorsAPI } from '../services/api';
import toast from 'react-hot-toast';

export default function AuthorForm({ author, onClose, onSave }) {
    const [formData, setFormData] = useState({
        firstName: '',
        lastName: '',
        biography: '',
        nationality: '',
        website: '',
        birthDate: ''
    });

    useEffect(() => {
        if (author) {
            setFormData({
                firstName: author.firstName || '',
                lastName: author.lastName || '',
                biography: author.biography || '',
                nationality: author.nationality || '',
                website: author.website || '',
                birthDate: author.birthDate || ''
            });
        }
    }, [author]);

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const data = {
                ...formData,
                birthDate: formData.birthDate || null
            };

            if (author?.id) {
                await authorsAPI.update(author.id, data);
            } else {
                await authorsAPI.create(data);
            }
            onSave();
        } catch (error) {
            toast.error(error.response?.data || 'Failed to save author');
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
                        <h2 className="text-2xl font-bold bg-gradient-to-r from-purple-500 to-pink-500 bg-clip-text text-transparent">
                            {author ? 'Edit Author' : 'Add New Author'}
                        </h2>
                        <button onClick={onClose} className="p-2 hover:bg-gray-100 dark:hover:bg-gray-700 rounded-lg">
                            <FiX className="text-xl" />
                        </button>
                    </div>

                    <form onSubmit={handleSubmit} className="space-y-4">
                        <div className="grid grid-cols-2 gap-4">
                            <div>
                                <label className="block text-sm font-medium mb-2">First Name *</label>
                                <input
                                    type="text"
                                    required
                                    value={formData.firstName}
                                    onChange={(e) => setFormData({ ...formData, firstName: e.target.value })}
                                    className="input-field"
                                    placeholder="John"
                                />
                            </div>
                            <div>
                                <label className="block text-sm font-medium mb-2">Last Name *</label>
                                <input
                                    type="text"
                                    required
                                    value={formData.lastName}
                                    onChange={(e) => setFormData({ ...formData, lastName: e.target.value })}
                                    className="input-field"
                                    placeholder="Doe"
                                />
                            </div>
                        </div>

                        <div className="grid grid-cols-2 gap-4">
                            <div>
                                <label className="block text-sm font-medium mb-2">Nationality</label>
                                <input
                                    type="text"
                                    value={formData.nationality}
                                    onChange={(e) => setFormData({ ...formData, nationality: e.target.value })}
                                    className="input-field"
                                    placeholder="American"
                                />
                            </div>
                            <div>
                                <label className="block text-sm font-medium mb-2">Birth Date</label>
                                <input
                                    type="date"
                                    value={formData.birthDate}
                                    onChange={(e) => setFormData({ ...formData, birthDate: e.target.value })}
                                    className="input-field"
                                />
                            </div>
                        </div>

                        <div>
                            <label className="block text-sm font-medium mb-2">Website</label>
                            <input
                                type="url"
                                value={formData.website}
                                onChange={(e) => setFormData({ ...formData, website: e.target.value })}
                                className="input-field"
                                placeholder="https://author-website.com"
                            />
                        </div>

                        <div>
                            <label className="block text-sm font-medium mb-2">Biography</label>
                            <textarea
                                rows={5}
                                value={formData.biography}
                                onChange={(e) => setFormData({ ...formData, biography: e.target.value })}
                                className="input-field"
                                placeholder="Enter author biography..."
                            />
                        </div>

                        <div className="flex gap-4 pt-4">
                            <button type="submit" className="btn-primary flex-1">
                                {author ? 'Update Author' : 'Add Author'}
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
