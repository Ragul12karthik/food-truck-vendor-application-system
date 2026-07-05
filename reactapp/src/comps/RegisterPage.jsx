import React, { useState } from 'react';
import axios from 'axios';
import '../css/LoginPage.css';

const Register = ({ onRegister, switchToLogin }) => {
    const [name, setName] = useState('');
    const [email, setEmail] = useState('');
    const [phoneNumber, setPhoneNumber] = useState('');
    const [address, setAddress] = useState('');
    const [password, setPassword] = useState('');
    const [error, setError] = useState('');
    const BASE_URL_1 = 'https://8080-ddaafeadaccddcacbeacdbbfecbffbbdeeecceea.premiumproject.examly.io/api/vendors/register';
    const BASE_URL_2 = 'http://localhost:8080/api/vendors/register';

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError('');

        const vendorData = {
            name,
            emailId: email,
            phoneNumber,
            address,
            password
        };

        try {
            const response = await axios.post(
                `${BASE_URL_1}`,
                vendorData,
                {
                    headers: {
                        'Content-Type': 'application/json',
                    },
                }
            );

            onRegister(response.data);

        } catch (error) {
            if (error.response) {
                if (error.response.status === 400) {
                    console.error('Validation Error:', error.response.data);
                    setError(error.response.data || 'Validation failed.');
                } else if (error.response.status === 404) {
                    setError('Resource not found.');
                } else {
                    setError(`An error occurred with status: ${error.response.status}`);
                }
            } else if (error.request) {
                console.error('No response received:', error.request);
                setError('No response from server. Please try again.');
            } else {
                console.error('Request setup error:', error.message);
                setError('An error occurred. Please try again.');
            }
        }
    };
    return (
        <div className="auth-container">
            <div className="auth-form-wrapper">
                <div className="auth-form-content">
                    <div className="auth-header">
                        <h1>Create Your Account</h1>
                        <p>Join our food truck vendor community and start serving delicious meals</p>
                    </div>

                    <form className="auth-form" onSubmit={handleSubmit}>
                        <div className="form-group">
                            <label htmlFor="name">Business Name</label>
                            <input
                                type="text"
                                id="name"
                                value={name}
                                onChange={(e) => setName(e.target.value)}
                                placeholder="Enter your business name"
                                required
                            />
                        </div>

                        <div className="form-group">
                            <label htmlFor="email">Email</label>
                            <input
                                type="email"
                                id="email"
                                value={email}
                                onChange={(e) => setEmail(e.target.value)}
                                placeholder="Enter your email address"
                                required
                            />
                        </div>

                        <div className="form-group">
                            <label htmlFor="phone">Phone Number</label>
                            <input
                                type="tel"
                                id="phone"
                                value={phoneNumber}
                                onChange={(e) => setPhoneNumber(e.target.value)}
                                placeholder="Enter your phone number"
                                required
                            />
                        </div>

                        <div className="form-group">
                            <label htmlFor="address">Business Address</label>
                            <input
                                type="text"
                                id="address"
                                value={address}
                                onChange={(e) => setAddress(e.target.value)}
                                placeholder="Enter your business address"
                                required
                            />
                        </div>

                        <div className="form-group">
                            <label htmlFor="password">Password</label>
                            <input
                                type="password"
                                id="password"
                                value={password}
                                onChange={(e) => setPassword(e.target.value)}
                                placeholder="Create a strong password"
                                required
                            />
                        </div>

                        {error && <div className="error-message">{error}</div>}

                        <button type="submit" className="submit-btn">Create Account</button>
                    </form>

                    <div className="auth-footer">
                        Already have an account? <a href="#" onClick={switchToLogin}>Sign In</a>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default Register;