import { motion } from 'framer-motion';
import { FiEdit, FiTrash2, FiMail, FiPhone, FiGlobe, FiMapPin } from 'react-icons/fi';

export default function PublisherCard({ publisher, onEdit, onDelete }) {
    const initial = publisher.name?.charAt(0) || 'P';

    return (
        <motion.div
            className="card group hover:shadow-2xl"
            whileHover={{ y: -5 }}
            initial={{ opacity: 0, y: 20 }}
            animate={{ opacity: 1, y: 0 }}
        >
            <div className="flex items-start space-x-4 mb-4">
                <div className="w-16 h-16 rounded-lg bg-gradient-to-br from-green-500 to-emerald-500 flex items-center justify-center text-white text-2xl font-bold flex-shrink-0">
                    {initial}
                </div>
                <div className="flex-1">
                    <h3 className="font-bold text-xl">{publisher.name}</h3>
                    {publisher.country && (
                        <div className="flex items-center space-x-1 text-gray-600 dark:text-gray-400 text-sm mt-1">
                            <FiMapPin className="text-xs" />
                            <span>{publisher.country}</span>
                        </div>
                    )}
                </div>
            </div>

            <div className="space-y-2 mb-4">
                {publisher.email && (
                    <div className="flex items-center space-x-2 text-sm text-gray-600 dark:text-gray-400">
                        <FiMail className="text-green-500" />
                        <a href={`mailto:${publisher.email}`} className="hover:text-green-500">
                            {publisher.email}
                        </a>
                    </div>
                )}
                {publisher.phoneNumber && (
                    <div className="flex items-center space-x-2 text-sm text-gray-600 dark:text-gray-400">
                        <FiPhone className="text-green-500" />
                        <span>{publisher.phoneNumber}</span>
                    </div>
                )}
                {publisher.website && (
                    <div className="flex items-center space-x-2 text-sm">
                        <FiGlobe className="text-green-500" />
                        <a
                            href={publisher.website}
                            target="_blank"
                            rel="noopener noreferrer"
                            className="text-green-500 hover:text-green-600"
                        >
                            Visit Website
                        </a>
                    </div>
                )}
            </div>

            {publisher.address && (
                <p className="text-gray-600 dark:text-gray-400 text-sm mb-4">
                    {publisher.address}
                </p>
            )}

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
