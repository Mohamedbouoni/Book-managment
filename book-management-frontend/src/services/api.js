import axios from 'axios';

const API_BASE_URL = 'http://localhost:8090/api';

const api = axios.create({
    baseURL: API_BASE_URL,
    headers: {
        'Content-Type': 'application/json'
    }
});

// Books API
export const booksAPI = {
    getAll: () => api.get('/books'),
    getById: (id) => api.get(`/books/${id}`),
    create: (data) => api.post('/books/saveBook', data),
    update: (id, data) => api.put(`/books/${id}`, data),
    delete: (id) => api.delete(`/books/${id}`)
};

// Authors API
export const authorsAPI = {
    getAll: () => api.get('/authors/all'),
    getById: (id) => api.get(`/authors/${id}`),
    create: (data) => api.post('/authors', data),
    update: (id, data) => api.put(`/authors/${id}`, data),
    delete: (id) => api.delete(`/authors/${id}`),
    getBooks: (id) => api.get(`/authors/${id}/books`)
};

// Publishers API
export const publishersAPI = {
    getAll: () => api.get('/publishers/all'),
    getById: (id) => api.get(`/publishers/${id}`),
    create: (data) => api.post('/publishers', data),
    update: (id, data) => api.put(`/publishers/${id}`, data),
    delete: (id) => api.delete(`/publishers/${id}`),
    getBooks: (id) => api.get(`/publishers/${id}/books`)
};

// Tags API
export const tagsAPI = {
    getAll: () => api.get('/tags/all'),
    getById: (id) => api.get(`/tags/${id}`),
    create: (data) => api.post('/tags', data),
    update: (id, data) => api.put(`/tags/${id}`, data),
    delete: (id) => api.delete(`/tags/${id}`)
};

// Reviews API
export const reviewsAPI = {
    getAll: () => api.get('/reviews'),
    getByBook: (bookId) => api.get(`/reviews/book/${bookId}`),
    create: (data) => api.post('/reviews', data),
    update: (id, data) => api.put(`/reviews/${id}`, data),
    delete: (id) => api.delete(`/reviews/${id}`)
};

// Series API
export const seriesAPI = {
    getAll: () => api.get('/series/all'),
    getById: (id) => api.get(`/series/${id}`),
    create: (data) => api.post('/series', data),
    update: (id, data) => api.put(`/series/${id}`, data),
    delete: (id) => api.delete(`/series/${id}`)
};

// Reading Lists API
export const readingListsAPI = {
    getAll: () => api.get('/reading-lists/all'),
    getById: (id) => api.get(`/reading-lists/${id}`),
    create: (data) => api.post('/reading-lists', data),
    update: (id, data) => api.put(`/reading-lists/${id}`, data),
    delete: (id) => api.delete(`/reading-lists/${id}`),
    addBook: (listId, bookId) => api.post(`/reading-lists/${listId}/books/${bookId}`),
    removeBook: (listId, bookId) => api.delete(`/reading-lists/${listId}/books/${bookId}`)
};

// Search API
export const searchAPI = {
    byTitle: (keyword) => api.get(`/search/title?keyword=${keyword}`),
    byAuthor: (keyword) => api.get(`/search/author?keyword=${keyword}`),
    byPrice: (min, max) => api.get(`/search/price?min=${min}&max=${max}`),
    inStock: () => api.get('/search/in-stock')
};

export default api;
