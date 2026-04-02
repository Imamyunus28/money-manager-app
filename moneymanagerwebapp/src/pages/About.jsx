import Header from "../components/Header.jsx";
import {Users, Target, Heart, Award, Wallet, BarChart3} from "lucide-react";
import {Link} from "react-router-dom";

const About = () => {
    return (
        <div className="bg-white font-sans text-gray-800">
            <Header />
            <main>
                {/* Hero Section */}
                <section className="text-center py-20 md:py-32">
                    <div className="container mx-auto px-4">
                        <h1 className="text-4xl md:text-6xl font-extrabold tracking-tight text-gray-900 leading-tight">
                            About Money Manager
                        </h1>
                        <p className="mt-4 max-w-2xl mx-auto text-lg md:text-xl text-gray-500">
                            Empowering individuals to take control of their financial future
                        </p>
                    </div>
                </section>

                {/* Mission Section */}
                <section className="py-16 md:py-20">
                    <div className="container mx-auto px-4">
                        <div className="grid grid-cols-1 md:grid-cols-2 gap-12 items-center">
                            <div>
                                <h2 className="text-3xl md:text-4xl font-bold mb-6 text-gray-900">Our Mission</h2>
                                <p className="text-gray-600 text-lg mb-4">
                                    At Money Manager, we believe that managing personal finances shouldn't be complicated. 
                                    Our mission is to empower individuals to take control of their financial future by providing 
                                    an intuitive, powerful platform for tracking income, expenses, and building healthy financial habits.
                                </p>
                                <p className="text-gray-600 text-lg">
                                    We're committed to making financial literacy accessible to everyone, regardless of their 
                                    technical background or financial expertise.
                                </p>
                            </div>
                            <div className="bg-gradient-to-br from-purple-100 to-purple-50 p-8 rounded-2xl shadow-lg">
                                <Target className="w-24 h-24 text-purple-600 mx-auto mb-4" />
                                <h3 className="text-center text-xl font-semibold text-gray-900">Goal-Oriented Design</h3>
                            </div>
                        </div>
                    </div>
                </section>

                {/* Core Values */}
                <section className="py-16 md:py-20 bg-gray-50">
                    <div className="container mx-auto px-4">
                        <h2 className="text-3xl md:text-4xl font-bold mb-12 text-center text-gray-900">Our Core Values</h2>
                        <div className="grid grid-cols-1 md:grid-cols-2 gap-8">
                            {/* Value Card 1 */}
                            <div className="bg-white p-8 rounded-2xl shadow-md hover:shadow-xl transition-shadow border border-gray-100">
                                <Heart className="w-12 h-12 text-purple-600 mb-4" />
                                <h3 className="text-xl font-bold mb-3 text-gray-900">User-Centric</h3>
                                <p className="text-gray-600">
                                    We design every feature with you in mind, ensuring our platform is intuitive, accessible, 
                                    and truly helpful in your financial journey.
                                </p>
                            </div>

                            {/* Value Card 2 */}
                            <div className="bg-white p-8 rounded-2xl shadow-md hover:shadow-xl transition-shadow border border-gray-100">
                                <Award className="w-12 h-12 text-purple-600 mb-4" />
                                <h3 className="text-xl font-bold mb-3 text-gray-900">Excellence</h3>
                                <p className="text-gray-600">
                                    We strive for excellence in everything we do, from code quality to user experience, 
                                    delivering a premium product that you can trust.
                                </p>
                            </div>

                            {/* Value Card 3 */}
                            <div className="bg-white p-8 rounded-2xl shadow-md hover:shadow-xl transition-shadow border border-gray-100">
                                <Users className="w-12 h-12 text-purple-600 mb-4" />
                                <h3 className="text-xl font-bold mb-3 text-gray-900">Community</h3>
                                <p className="text-gray-600">
                                    We're building a community of financially conscious individuals who support and learn 
                                    from each other.
                                </p>
                            </div>

                            {/* Value Card 4 */}
                            <div className="bg-white p-8 rounded-2xl shadow-md hover:shadow-xl transition-shadow border border-gray-100">
                                <Target className="w-12 h-12 text-purple-600 mb-4" />
                                <h3 className="text-xl font-bold mb-3 text-gray-900">Privacy & Security</h3>
                                <p className="text-gray-600">
                                    Your financial data is precious. We employ industry-leading security measures to keep 
                                    your information safe and private.
                                </p>
                            </div>
                        </div>
                    </div>
                </section>

                {/* Features Section */}
                <section className="py-16 md:py-20">
                    <div className="container mx-auto px-4">
                        <h2 className="text-3xl md:text-4xl font-bold mb-12 text-center text-gray-900">What We Offer</h2>
                        <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
                            <div className="text-center">
                                <div className="bg-gradient-to-br from-purple-100 to-purple-50 rounded-full w-20 h-20 flex items-center justify-center mx-auto mb-4 shadow-md">
                                    <Wallet className="w-10 h-10 text-purple-600" />
                                </div>
                                <h3 className="text-xl font-bold mb-2 text-gray-900">Smart Tracking</h3>
                                <p className="text-gray-600">
                                    Track income and expenses with ease, categorize transactions, and gain insights into your spending habits.
                                </p>
                            </div>

                            <div className="text-center">
                                <div className="bg-gradient-to-br from-purple-100 to-purple-50 rounded-full w-20 h-20 flex items-center justify-center mx-auto mb-4 shadow-md">
                                    <BarChart3 className="w-10 h-10 text-purple-600" />
                                </div>
                                <h3 className="text-xl font-bold mb-2 text-gray-900">Visual Analytics</h3>
                                <p className="text-gray-600">
                                    Beautiful charts and visualizations help you understand your financial data at a glance.
                                </p>
                            </div>

                            <div className="text-center">
                                <div className="bg-gradient-to-br from-purple-100 to-purple-50 rounded-full w-20 h-20 flex items-center justify-center mx-auto mb-4 shadow-md">
                                    <Target className="w-10 h-10 text-purple-600" />
                                </div>
                                <h3 className="text-xl font-bold mb-2 text-gray-900">Goal Setting</h3>
                                <p className="text-gray-600">
                                    Set and achieve financial goals with our goal-tracking features and progress monitoring.
                                </p>
                            </div>
                        </div>
                    </div>
                </section>

                {/* CTA Section */}
                <section className="py-16 md:py-20 bg-gray-50">
                    <div className="container mx-auto px-4 text-center">
                        <h2 className="text-3xl md:text-4xl font-bold mb-6 text-gray-900">Ready to Take Control?</h2>
                        <p className="text-lg text-gray-600 mb-8 max-w-2xl mx-auto">
                            Join thousands of users who are already managing their finances smarter with Money Manager.
                        </p>
                        <Link 
                            to="/signup" 
                            className="inline-block bg-purple-600 text-white px-8 py-3 rounded-lg font-semibold hover:bg-purple-700 transition-all shadow-md"
                        >
                            Get Started Today
                        </Link>
                    </div>
                </section>
            </main>
        </div>
    )
}

export default About;
