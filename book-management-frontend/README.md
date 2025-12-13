# BookHub Frontend

Modern React frontend for the Book Management System.

## 🚀 Quick Start

### 1. Install Dependencies
```bash
cd book-management-frontend
npm install
```

### 2. Start Development Server
```bash
npm run dev
```

The app will run on `http://localhost:3000`

### 3. Make Sure Backend is Running
- Spring Boot backend should be running on `http://localhost:8090`
- MySQL database should be running

## ✨ Features

- 📚 **Book Management** - Add, edit, delete, and search books
- 👥 **Authors & Publishers** - Manage authors and publishers
- 🏷️ **Tags** - Organize books with color-coded tags
- ⭐ **Reviews & Ratings** - Rate and review books
- 📖 **Reading Lists** - Create custom reading lists
- 🌙 **Dark Mode** - Beautiful dark mode support
- 📱 **Responsive** - Works on mobile, tablet, and desktop
- ✨ **Animations** - Smooth transitions with Framer Motion

## 🎨 Design Features

- **Glassmorphism** cards with backdrop blur
- **Gradient** buttons and accents
- **Hover animations** on interactive elements
- **Grid/List view** toggle for books
- **Real-time search** with filtering
- **Toast notifications** for user feedback

## 📦 Tech Stack

- **React 18** - UI framework
- **Vite** - Build tool
- **Tailwind CSS** - Styling
- **React Router** - Navigation
- **Axios** - HTTP client
- **Framer Motion** - Animations
- **React Icons** - Icon library
- **React Hot Toast** - Notifications

## 🎯 Available Pages

- `/` - Home dashboard
- `/books` - Books management
- `/authors` - Authors list (coming soon)
- `/publishers` - Publishers list (coming soon)
- `/tags` - Tags management (coming soon)
- `/reviews` - Reviews (coming soon)
- `/reading-lists` - Reading lists (coming soon)

## 🛠️ Development Commands

```bash
# Install dependencies
npm install

# Start dev server
npm run dev

# Build for production
npm run build

# Preview production build
npm run preview
```

## 🌐 Environment

The app is configured to proxy API requests to `http://localhost:8090/api`

No environment variables needed for local development!

## 🎨 Customization

### Colors
Edit `tailwind.config.js` to change the color scheme:
```javascript
colors: {
  primary: { /* your colors */ },
  secondary: { /* your colors */ }
}
```

### API URL
Edit `src/services/api.js` to change the backend URL:
```javascript
const API_BASE_URL = 'your-api-url';
```

## 📝 Project Structure

```
src/
├── components/      # Reusable components
│   ├── Navbar.jsx
│   ├── BookCard.jsx
│   └── BookForm.jsx
├── pages/          # Page components
│   ├── Home.jsx
│   └── BooksPage.jsx
├── services/       # API services
│   └── api.js
├── App.jsx         # Main app component
├── main.jsx        # Entry point
└── index.css       # Global styles
```

## ✅ Next Steps

1. ✅ Basic setup complete
2. ⏳ Add Authors page
3. ⏳ Add Publishers page
4. ⏳ Add Tags management
5. ⏳ Add Reviews system
6. ⏳ Add Series tracking
7. ⏳ Add Reading Lists

Enjoy using BookHub! 📚✨
