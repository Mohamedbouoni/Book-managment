import { motion } from 'framer-motion';
import { FiEdit, FiTrash2, FiStar } from 'react-icons/fi';

export default function BookCard({ book, onEdit, onDelete, viewMode = 'grid' }) {
    if (viewMode === 'list') {
        return (
            <motion.div
                className="card flex items-center justify-between hover:shadow-xl"
                whileHover={{ scale: 1.02 }}
            >
                <div className="flex items-center space-x-4">
                    <div className="w-16 h-20 bg-gradient-to-br from-primary-500 to-secondary-500 rounded-lg flex items-center justify-center text-white font-bold">
                        {book.title.charAt(0)}
                    </div>
                    <div>
                        <h3 className="font-bold text-lg">{book.title}</h3>
                        <p className="text-gray-600 dark:text-gray-400">
                            {book.author?.firstName} {book.author?.lastName}
                        </p>
                        <p className="text-sm text-gray-500">{book.publisher?.name}</p>
                    </div>
                </div>
                <div className="flex items-center space-x-4">
                    <div className="text-right">
                        <p className="text-2xl font-bold text-primary-500">${book.price}</p>
                        <p className="text-sm text-gray-500">{book.quantity} in stock</p>
                    </div>
                    <div className="flex space-x-2">
                        <button onClick={onEdit} className="p-2 hover:bg-gray-100 dark:hover:bg-gray-700 rounded-lg transition-colors">
                            <FiEdit className="text-primary-500" />
                        </button>
                        <button onClick={onDelete} className="p-2 hover:bg-gray-100 dark:hover:bg-gray-700 rounded-lg transition-colors">
                            <FiTrash2 className="text-red-500" />
                        </button>
                    </div>
                </div>
            </motion.div>
        );
    }

    return (
        <motion.div
            className="card group hover:shadow-2xl cursor-pointer"
            whileHover={{ y: -5 }}
            initial={{ opacity: 0, y: 20 }}
            animate={{ opacity: 1, y: 0 }}
        >
            {/* Book Cover */}
            <div className="relative overflow-hidden rounded-lg mb-4 h-64 bg-gradient-to-br from-primary-500 to-secondary-500 flex items-center justify-center">
                <span className="text-8xl font-bold text-white opacity-20">
                    {book.title.charAt(0)}
                </span>
                {book.averageRating && (
                    <div className="absolute top-2 right-2 bg-white dark:bg-gray-800 px-2 py-1 rounded-lg flex items-center space-x-1">
                        <FiStar className="text-yellow-500 fill-current" />
                        <span className="text-sm font-bold">{book.averageRating.toFixed(1)}</span>
                    </div>
                )}
            </div>

            {/* Book Info */}
            <div className="space-y-2">
                <h3 className="font-bold text-lg line-clamp-2">{book.title}</h3>
                <p className="text-gray-600 dark:text-gray-400 text-sm">
                    {book.author?.firstName} {book.author?.lastName}
                </p>
                <p className="text-xs text-gray-500">{book.publisher?.name}</p>

                {book.tags && book.tags.length > 0 && (
                    <div className="flex flex-wrap gap-1">
                        {book.tags.slice(0, 2).map(tag => (
                            <span
                                key={tag.id}
                                className="px-2 py-1 text-xs rounded-full"
                                style={{ backgroundColor: tag.colorCode + '20', color: tag.colorCode }}
                            >
                                {tag.name}
                            </span>
                        ))}
                    </div>
                )}

                <div className="flex items-center justify-between pt-4 border-t dark:border-gray-700">
                    <span className="text-2xl font-bold text-primary-500">${book.price}</span>
                    <span className="text-sm text-gray-500">{book.quantity} in stock</span>
                </div>

                {/* Actions */}
                <div className="flex gap-2 pt-2 opacity-0 group-hover:opacity-100 transition-opacity">
                    <button
                        onClick={(e) => {
                            e.stopPropagation();
                            onEdit();
                        }}
                        className="flex-1 btn-secondary text-sm py-1"
                    >
                        <FiEdit className="inline mr-1" /> Edit
                    </button>
                    <button
                        onClick={(e) => {
                            e.stopPropagation();
                            onDelete();
                        }}
                        className="flex-1 bg-red-500 text-white text-sm py-1 px-3 rounded-lg hover:bg-red-600 transition-colors"
                    >
                        <FiTrash2 className="inline mr-1" /> Delete
                    </button>
                </div>
            </div>
        </motion.div>
    );
}
