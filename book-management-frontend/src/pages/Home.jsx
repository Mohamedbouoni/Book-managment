import { motion } from 'framer-motion';
import { Link } from 'react-router-dom';
import { FiBook, FiUsers, FiTrendingUp, FiStar } from 'react-icons/fi';

export default function Home() {
    const stats = [
        { icon: FiBook, label: 'Total Books', value: '1,234', color: 'from-blue-500 to-cyan-500' },
        { icon: FiUsers, label: 'Authors', value: '156', color: 'from-purple-500 to-pink-500' },
        { icon: FiTrendingUp, label: 'Publishers', value: '89', color: 'from-green-500 to-emerald-500' },
        { icon: FiStar, label: 'Reviews', value: '2,567', color: 'from-yellow-500 to-orange-500' }
    ];

    return (
        <div className="container mx-auto px-6 py-8">
            {/* Hero Section */}
            <motion.div
                className="text-center mb-16"
                initial={{ opacity: 0, y: 20 }}
                animate={{ opacity: 1, y: 0 }}
            >
                <h1 className="text-6xl font-bold mb-4">
                    <span className="bg-gradient-to-r from-primary-500 via-secondary-500 to-pink-500 bg-clip-text text-transparent">
                        Welcome to BookHub
                    </span>
                </h1>
                <p className="text-xl text-gray-600 dark:text-gray-400 mb-8">
                    Your comprehensive book management system
                </p>
                <Link to="/books" className="btn-primary inline-block">
                    Explore Books
                </Link>
            </motion.div>

            {/* Stats Grid */}
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-16">
                {stats.map((stat, index) => (
                    <motion.div
                        key={stat.label}
                        className="card"
                        initial={{ opacity: 0, y: 20 }}
                        animate={{ opacity: 1, y: 0 }}
                        transition={{ delay: index * 0.1 }}
                        whileHover={{ y: -5 }}
                    >
                        <div className={`w-12 h-12 rounded-lg bg-gradient-to-br ${stat.color} flex items-center justify-center mb-4`}>
                            <stat.icon className="text-2xl text-white" />
                        </div>
                        <p className="text-gray-600 dark:text-gray-400 text-sm mb-1">{stat.label}</p>
                        <p className="text-3xl font-bold">{stat.value}</p>
                    </motion.div>
                ))}
            </div>

            {/* Features Grid */}
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
                {[
                    {
                        title: 'Manage Books',
                        description: 'Add, edit, and organize your book collection',
                        link: '/books',
                        gradient: 'from-blue-500 to-cyan-500'
                    },
                    {
                        title: 'Track Authors',
                        description: 'Keep track of your favorite authors',
                        link: '/authors',
                        gradient: 'from-purple-500 to-pink-500'
                    },
                    {
                        title: 'Publishers',
                        description: 'Manage publisher information',
                        link: '/publishers',
                        gradient: 'from-green-500 to-emerald-500'
                    },
                    {
                        title: 'Tags & Categories',
                        description: 'Organize books with tags and categories',
                        link: '/tags',
                        gradient: 'from-yellow-500 to-orange-500'
                    },
                    {
                        title: 'Reviews & Ratings',
                        description: 'Read and write book reviews',
                        link: '/reviews',
                        gradient: 'from-red-500 to-pink-500'
                    },
                    {
                        title: 'Reading Lists',
                        description: 'Create and manage reading lists',
                        link: '/reading-lists',
                        gradient: 'from-indigo-500 to-purple-500'
                    }
                ].map((feature, index) => (
                    <Link key={feature.title} to={feature.link}>
                        <motion.div
                            className="card group cursor-pointer"
                            initial={{ opacity: 0, scale: 0.9 }}
                            animate={{ opacity: 1, scale: 1 }}
                            transition={{ delay: index * 0.1 }}
                            whileHover={{ y: -5, scale: 1.02 }}
                        >
                            <div className={`h-2 w-20 rounded-full bg-gradient-to-r ${feature.gradient} mb-4`} />
                            <h3 className="text-xl font-bold mb-2 group-hover:text-primary-500 transition-colors">
                                {feature.title}
                            </h3>
                            <p className="text-gray-600 dark:text-gray-400">{feature.description}</p>
                        </motion.div>
                    </Link>
                ))}
            </div>
        </div>
    );
}
