import Header from "../components/Header.jsx";
import {Mail, Phone, MapPin, Send} from "lucide-react";
import {useState} from "react";
import toast from "react-hot-toast";

const Contact = () => {
    const [formData, setFormData] = useState({
        name: '',
        email: '',
        phone: '',
        subject: '',
        message: ''
    });

    const [loading, setLoading] = useState(false);

    const handleChange = (e) => {
        const {name, value} = e.target;
        setFormData(prev => ({
            ...prev,
            [name]: value
        }));
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        // Validation
        if (!formData.name || !formData.email || !formData.subject || !formData.message) {
            toast.error('Please fill in all required fields');
            return;
        }

        // Email validation
        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!emailRegex.test(formData.email)) {
            toast.error('Please enter a valid email address');
            return;
        }

        setLoading(true);

        try {
            // Simulate API call - replace with your actual endpoint
            // const response = await axiosConfig.post(API_ENDPOINTS.CONTACT, formData);
            
            // For now, just show success message
            setTimeout(() => {
                toast.success('Message sent successfully! We will get back to you soon.');
                setFormData({
                    name: '',
                    email: '',
                    phone: '',
                    subject: '',
                    message: ''
                });
            }, 1000);
        } catch (error) {
            console.error('Error sending message:', error);
            toast.error('Failed to send message. Please try again.');
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="bg-white font-sans text-gray-800">
            <Header />
            <main>
                {/* Hero Section */}
                <section className="text-center py-20 md:py-32">
                    <div className="container mx-auto px-4">
                        <h1 className="text-4xl md:text-6xl font-extrabold tracking-tight text-gray-900 leading-tight">
                            Get in Touch
                        </h1>
                        <p className="mt-4 max-w-2xl mx-auto text-lg md:text-xl text-gray-500">
                            We'd love to hear from you. Send us a message and we'll respond as soon as possible.
                        </p>
                    </div>
                </section>

                {/* Contact Information */}
                <section className="py-16 md:py-20 bg-gray-50">
                    <div className="container mx-auto px-4">
                        <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
                            {/* Email */}
                            <div className="text-center">
                                <div className="bg-gradient-to-br from-purple-600 to-purple-700 text-white rounded-full w-20 h-20 flex items-center justify-center mx-auto mb-4 shadow-md">
                                    <Mail className="w-10 h-10" />
                                </div>
                                <h3 className="text-xl font-bold mb-2 text-gray-900">Email</h3>
                                <a href="mailto:support@moneymanager.com" className="text-purple-600 hover:text-purple-700 font-medium">
                                    support@moneymanager.com
                                </a>
                            </div>

                            {/* Phone */}
                            <div className="text-center">
                                <div className="bg-gradient-to-br from-purple-600 to-purple-700 text-white rounded-full w-20 h-20 flex items-center justify-center mx-auto mb-4 shadow-md">
                                    <Phone className="w-10 h-10" />
                                </div>
                                <h3 className="text-xl font-bold mb-2 text-gray-900">Phone</h3>
                                <a href="tel:+1234567890" className="text-purple-600 hover:text-purple-700 font-medium">
                                    +1 (234) 567-890
                                </a>
                            </div>

                            {/* Address */}
                            <div className="text-center">
                                <div className="bg-gradient-to-br from-purple-600 to-purple-700 text-white rounded-full w-20 h-20 flex items-center justify-center mx-auto mb-4 shadow-md">
                                    <MapPin className="w-10 h-10" />
                                </div>
                                <h3 className="text-xl font-bold mb-2 text-gray-900">Location</h3>
                                <p className="text-gray-600">
                                    123 Finance Street<br />
                                    Business City, BC 12345
                                </p>
                            </div>
                        </div>
                    </div>
                </section>

                {/* Contact Form Section */}
                <section className="py-16 md:py-20">
                    <div className="container mx-auto px-4 max-w-2xl">
                        <h2 className="text-3xl md:text-4xl font-bold mb-12 text-center text-gray-900">Send us a Message</h2>

                        <form onSubmit={handleSubmit} className="bg-gray-50 p-8 rounded-2xl shadow-md border border-gray-100">
                            {/* Name Field */}
                            <div className="mb-6">
                                <label htmlFor="name" className="block text-gray-700 font-semibold mb-2">
                                    Full Name *
                                </label>
                                <input
                                    type="text"
                                    id="name"
                                    name="name"
                                    value={formData.name}
                                    onChange={handleChange}
                                    placeholder="Your full name"
                                    className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-purple-600 focus:border-transparent"
                                    required
                                />
                            </div>

                            {/* Email Field */}
                            <div className="mb-6">
                                <label htmlFor="email" className="block text-gray-700 font-semibold mb-2">
                                    Email Address *
                                </label>
                                <input
                                    type="email"
                                    id="email"
                                    name="email"
                                    value={formData.email}
                                    onChange={handleChange}
                                    placeholder="your.email@example.com"
                                    className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-purple-600 focus:border-transparent"
                                    required
                                />
                            </div>

                            {/* Phone Field */}
                            <div className="mb-6">
                                <label htmlFor="phone" className="block text-gray-700 font-semibold mb-2">
                                    Phone Number
                                </label>
                                <input
                                    type="tel"
                                    id="phone"
                                    name="phone"
                                    value={formData.phone}
                                    onChange={handleChange}
                                    placeholder="(123) 456-7890"
                                    className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-purple-600 focus:border-transparent"
                                />
                            </div>

                            {/* Subject Field */}
                            <div className="mb-6">
                                <label htmlFor="subject" className="block text-gray-700 font-semibold mb-2">
                                    Subject *
                                </label>
                                <input
                                    type="text"
                                    id="subject"
                                    name="subject"
                                    value={formData.subject}
                                    onChange={handleChange}
                                    placeholder="What is this about?"
                                    className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-purple-600 focus:border-transparent"
                                    required
                                />
                            </div>

                            {/* Message Field */}
                            <div className="mb-8">
                                <label htmlFor="message" className="block text-gray-700 font-semibold mb-2">
                                    Message *
                                </label>
                                <textarea
                                    id="message"
                                    name="message"
                                    value={formData.message}
                                    onChange={handleChange}
                                    placeholder="Please share your message here..."
                                    rows="6"
                                    className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:outline-none focus:ring-2 focus:ring-purple-600 focus:border-transparent resize-none"
                                    required
                                ></textarea>
                            </div>

                            {/* Submit Button */}
                            <button
                                type="submit"
                                disabled={loading}
                                className="w-full bg-purple-600 text-white px-6 py-3 rounded-lg font-semibold hover:bg-purple-700 transition-all flex items-center justify-center gap-2 disabled:bg-gray-400 shadow-md"
                            >
                                <Send className="w-5 h-5" />
                                {loading ? 'Sending...' : 'Send Message'}
                            </button>

                            <p className="text-gray-500 text-sm mt-4 text-center">
                                * Required fields
                            </p>
                        </form>
                    </div>
                </section>

                {/* FAQ Section */}
                <section className="py-16 md:py-20 bg-gray-50">
                    <div className="container mx-auto px-4">
                        <h2 className="text-3xl md:text-4xl font-bold mb-12 text-center text-gray-900">Frequently Asked Questions</h2>

                        <div className="grid grid-cols-1 md:grid-cols-2 gap-6 max-w-4xl mx-auto">
                            <div className="bg-white p-6 rounded-xl shadow-md border border-gray-100">
                                <h3 className="text-lg font-bold text-gray-900 mb-2">What is the response time?</h3>
                                <p className="text-gray-600">
                                    We typically respond to all inquiries within 24 hours during business days.
                                </p>
                            </div>

                            <div className="bg-white p-6 rounded-xl shadow-md border border-gray-100">
                                <h3 className="text-lg font-bold text-gray-900 mb-2">Do you offer customer support?</h3>
                                <p className="text-gray-600">
                                    Yes! Our support team is available to help with any questions or issues you may encounter.
                                </p>
                            </div>

                            <div className="bg-white p-6 rounded-xl shadow-md border border-gray-100">
                                <h3 className="text-lg font-bold text-gray-900 mb-2">How can I report a bug?</h3>
                                <p className="text-gray-600">
                                    Please use this contact form to describe the bug in detail, and our team will investigate and fix it promptly.
                                </p>
                            </div>

                            <div className="bg-white p-6 rounded-xl shadow-md border border-gray-100">
                                <h3 className="text-lg font-bold text-gray-900 mb-2">Can I suggest a feature?</h3>
                                <p className="text-gray-600">
                                    Absolutely! We love hearing feature suggestions. Please contact us with your ideas, and we'll consider them for future updates.
                                </p>
                            </div>
                        </div>
                    </div>
                </section>
            </main>
        </div>
    )
}

export default Contact;
