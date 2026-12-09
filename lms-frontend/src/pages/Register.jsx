import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { authApi } from '../services/api';

export default function Register() {
    const navigate = useNavigate();

    const [form, setForm] = useState({
        username: '',
        password: '',
        role: 'EMPLOYEE'
    });

    const [confirmPassword, setConfirmPassword] = useState('');
    const [message, setMessage] = useState('');
    const [error, setError] = useState('');

    const handleRegister = async (e) => {
        e.preventDefault();
        setError('');
        setMessage('');

        if (form.password !== confirmPassword) {
            setError('Passwords do not match');
            return;
        }

        try {
            await authApi.register(form);
            setMessage('Registration successful! Redirecting to login...');

            setTimeout(() => navigate('/login'), 1500);
        } catch (err) {
            setError(err.response?.data?.message || 'Registration failed');
        }
    };

    return (
        <div className="auth-panel">
            <div className="auth-form-wrap">
                <h2>Create your account</h2>
                <p className="auth-sub">Register to access LeaveFlow.</p>

                {error && <p style={{color:'red'}}>{error}</p>}
                {message && <p style={{color:'green'}}>{message}</p>}

                <form onSubmit={handleRegister} className="form-stack">
                    <label>Username
                        <input
                            required
                            value={form.username}
                            onChange={e => setForm({...form, username:e.target.value})}
                            placeholder="Enter username"
                        />
                    </label>

                    <label>Password
                        <input
                            required
                            type="password"
                            value={form.password}
                            onChange={e => setForm({...form, password:e.target.value})}
                            placeholder="Create password"
                        />
                    </label>

                    <label>Confirm Password
                        <input
                            required
                            type="password"
                            value={confirmPassword}
                            onChange={e => setConfirmPassword(e.target.value)}
                            placeholder="Confirm password"
                        />
                    </label>

                    <button className="btn btn-primary btn-full">
                        Create Account
                    </button>
                </form>

                <p className="auth-note">
                    Already have an account? <Link to="/login">Sign in</Link>
                </p>
            </div>
        </div>
    );
}