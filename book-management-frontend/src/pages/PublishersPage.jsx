import { useState, useEffect } from 'react';
import { motion } from 'framer-motion';
import { FiPlus, FiSearch } from 'react-icons/fi';
import { publishersAPI } from '../services/api';
import toast from 'react-hot-toast';
import PublisherCard from '../components/PublisherCard';
import PublisherForm from '../components/PublisherForm';

export default function PublishersPage() {
    const [publishers, setPublishers] = useState([]);
    const [loading, setLoading] = useState(true);
    const [searchTerm, setSearchTerm] = useState('');
    const [showForm, setShowForm] = useState(false);
    const [selectedPublisher, setSelectedPublisher] = useState(null);

    useEffect(() => {
        fetchPublishers();
    }, []);

    const fetchPublishers = async () => {
        try {
            const response = await publishersAPI.getAll();
            setPublishers(response.data);
        } catch (error) {
            toast.error('Failed to load publishers');
        } finally {
            setLoading(false);
        }
    };

    const handleSave = async () => {
        await fetchPublishers();
        setShowForm(false);
        setSelectedPublisher(null);
        toast.success('Publisher saved successfully!');
    };

    const handleDelete = async (id) => {
        if (window.confirm('Are you sure you want to delete this publisher?')) {
            try {
                await publishersAPI.delete(id);
                await fetchPublishers();
                toast.success('Publisher deleted successfully!');
            } catch (error) {
                toast.error('Failed to delete publisher');
            }
        }
    };

    const filteredPublishers = publishers.filter(publisher =>
        publisher.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
        publisher.country?.toLowerCase().includes(searchTerm.toLowerCase())
    );

    return (
        <div className="container mx-auto px-6 py-8">
            <div className="flex flex-col md:flex-row justify-between items-start md:items-center mb-8 space-y-4 md:space-y-0">
                <div>
                    <h1 className="text-4xl font-bold bg-gradient-to-r from-green-500 to-emerald-500 bg-clip-text text-transparent">
                        Publishers
                    </h1>
                    <p className="text-gray-600 dark:text-gray-400 mt-2">
                        {publishers.length} publishers in the database
                    </p>
                </div>
                <button onClick={() => setShowForm(true)} className="btn-primary flex items-center space-x-2">
                    <FiPlus />
                    <span>Add New Publisher</span>
                </button>
            </div>

            <div className="mb-8">
                <div className="relative">
                    <FiSearch className="absolute left-4 top-1/2 transform -translate-y-1/2 text-gray-400" />
                    <input
                        type="text"
                        placeholder="Search publishers..."
                        value={searchTerm}
                        onChange={(e) => setSearchTerm(e.target.value)}
                        className="input-field pl-12"
                    />
                </div>
            </div>

            {loading ? (
                <div className="flex justify-center items-center h-64">
                    <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-green-500"></div>
                </div>
            ) : (
                <motion.div
                    className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6"
                    initial={{ opacity: 0 }}
                    animate={{ opacity: 1 }}
                >
                    {filteredPublishers.map((publisher) => (
                        <PublisherCard
                            key={publisher.id}
                            publisher={publisher}
                            onEdit={() => {
                                setSelectedPublisher(publisher);
                                setShowForm(true);
                            }}
                            onDelete={() => handleDelete(publisher.id)}
                        />
                    ))}
                </motion.div>
            )}

            {filteredPublishers.length === 0 && !loading && (
                <div className="text-center py-12">
                    <p className="text-gray-500 text-lg">No publishers found</p>
                </div>
            )}

            {showForm && (
                <PublisherForm
                    publisher={selectedPublisher}
                    onClose={() => {
                        setShowForm(false);
                        setSelectedPublisher(null);
                    }}
                    onSave={handleSave}
                />
            )}
        </div>
    );
}
