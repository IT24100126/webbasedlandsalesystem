document.getElementById('registerForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    hideError();

    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;
    const confirmPassword = document.getElementById('confirmPassword').value;
    const phoneNumber = document.getElementById('phoneNumber').value;

    if (!validateEmail(email)) {
        showError('Please enter a valid email address');
        return;
    }

    if (password !== confirmPassword) {
        showError('Passwords do not match');
        return;
    }

    if (!validatePassword(password)) {
        showError('Password must be at least 8 characters');
        return;
    }

    if (!validatePhone(phoneNumber)) {
        showError('Phone number must be 10 digits');
        return;
    }

    const userData = {
        firstName: document.getElementById('firstName').value,
        lastName: document.getElementById('lastName').value,
        email: email,
        phoneNumber: phoneNumber,
        address: document.getElementById('address').value,
        role: document.getElementById('role').value,
        password: password
    };

    try {
        const response = await UserAPI.register(userData);
        alert('Registration successful! Please login.');
        window.location.href = '/pages/user/login.html';
    } catch (error) {
        showError(error.message || 'Registration failed. Please try again.');
    }
});