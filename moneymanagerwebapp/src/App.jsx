import {BrowserRouter, Navigate, Route, Routes, useLocation} from "react-router-dom";
import {AnimatePresence} from "framer-motion";
import Home from "./pages/Home.jsx";
import Income from "./pages/Income.jsx";
import Expense from "./pages/Expense.jsx";
import Category from "./pages/Category.jsx";
import Filter from "./pages/Filter.jsx";
import Login from "./pages/Login.jsx";
import Signup from "./pages/Signup.jsx";
import About from "./pages/About.jsx";
import Contact from "./pages/Contact.jsx";
import {Toaster} from "react-hot-toast";
import LandingPage from "./pages/LandingPage.jsx";
import PageTransition from "./components/PageTransition.jsx";

const App = () => {
    return (
        <>
            <Toaster />
            <BrowserRouter>
                <AnimatedRoutes />
            </BrowserRouter>
        </>
    )
}

const AnimatedRoutes = () => {
    const location = useLocation();

    return (
        <AnimatePresence mode="wait">
            <Routes location={location} key={location.pathname}>
                <Route path="/" element={<Root />} />
                <Route path="/home" element={<PageTransition><LandingPage /></PageTransition>} />
                <Route path="/about" element={<PageTransition><About /></PageTransition>} />
                <Route path="/contact" element={<PageTransition><Contact /></PageTransition>} />
                
                <Route path="/dashboard" element={<PageTransition><Home /></PageTransition>} />
                <Route path="/income" element={<PageTransition><Income /></PageTransition>} />
                <Route path="/expense" element={<PageTransition><Expense /></PageTransition>} />
                <Route path="/category" element={<PageTransition><Category /></PageTransition>} />
                <Route path="/filter" element={<PageTransition><Filter /></PageTransition>} />
                <Route path="/login" element={<PageTransition><Login /></PageTransition>} />
                <Route path="/signup" element={<PageTransition><Signup /></PageTransition>} />
            </Routes>
        </AnimatePresence>
    )
}

const Root = () => {
    const isAuthenticated = !!localStorage.getItem("token");
    return isAuthenticated ? (
        <Navigate to="/dashboard" />
    ) : (
      <Navigate to="/home" />
    );
}

export default App;