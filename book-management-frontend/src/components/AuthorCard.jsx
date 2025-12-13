import { motion } from 'framer-motion';
import { FiEdit, FiTrash2, FiGlobe, FiBook } from 'react-icons/fi';

export default function AuthorCard({ author, onEdit, onDelete }) {
    const initials = `${author.firstName?.charAt(0) || ''}${author.lastName?.charAt(0) || ''}`;

    return (
        <motion.div
            className="card group hover:shadow-2xl"
            whileHover={{ y: -5 }}
            initial={{ opacity: 0, y: 20 }}
            animate={{ opacity: 1, y: 0 }}
        >
            {/* Avatar */}
            <div className="flex items-start space-x-4 mb-4">
                <div className="w-20 h-20 rounded-full bg-gradient-to-br from-purple-500 to-pink-500 flex items-center justify-center text-white text-2xl font-bold flex-shrink-0">
                    {initials}
                </div>
                <div className="flex-1">
                    <h3 className="font-bold text-xl">{author.firstName} {author.lastName}</h3>
                    {author.nationality && (
                        <div className="flex items-center space-x-1 text-gray-600 dark:text-gray-400 text-sm mt-1">
                            <FiGlobe className="text-xs" />
                            <span>{author.nationality}</span>
                        </div>
                    )}
                </div>
            </div>

            {/* Biography */}
            {author.biography && (
                <p className="text-gray-600 dark:text-gray-400 text-sm line-clamp-3 mb-4">
                    {author.biography}
                </p>
            )}

            {/* Website */}
            {author.website && (
                <a
                    href={author.website}
                    target="_blank"
                    rel="noopener noreferrer"
                    className="text-purple-500 hover:text-purple-600 text-sm flex items-center space-x-1 mb-4"
                    onClick={(e) => e.stopPropagation()}
                >
                    <FiGlobe />
                    <span>Visit Website</span>
                </a>
            )}

            {/* Books Count */}
            {author.books && author.books.length > 0 && (
                <div className="flex items-center space-x-2 text-sm text-gray-500 mb-4">
                    <FiBook />
                    <span>{author.books.length} book{author.books.length !== 1 ? 's' : ''}</span>
                </div>
            )}

            {/* Actions */}
            <div className="flex gap-2 pt-4 border-t dark:border-gray-700 opacity-0 group-hover:opacity-100 transition-opacity">
                <button
                    onClick={(e) => {
                        e.stopPropagation();
                        onEdit();
                    }}
                    className="flex-1 btn-secondary text-sm py-2"
                >
                    <FiEdit className="inline mr-1" /> Edit
                </button>
                <button
                    onClick={(e) => {
                        e.stopPropagation();
                        onDelete();
                    }}
                    className="flex-1 bg-red-500 text-white text-sm py-2 px-3 rounded-lg hover:bg-red-600 transition-colors"
                >
                    <FiTrash2 className="inline mr-1" /> Delete
                </button>
            </div>
        </motion.div>
    );
}
