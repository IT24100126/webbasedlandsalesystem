document.getElementById('loginForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    hideError();

    const credentials = {
        email: document.getElementById('email').value,
        password: document.getElementById('password').value
    };

    try {
        const response = await UserAPI.login(credentials);

        if (response.success && response.user) {
            saveLoginData(response.user);

            switch(response.user.role) {
                case 'ADMIN':
                    window.location.href = '/pages/admin/dashboard.html';
                    break;
                case 'BUYER':
                    window.location.href = '/pages/buyer/dashboard.html';
                    break;
                case 'SELLER':
                    window.location.href = '/pages/seller/dashboard.html';
                    break;
                default:
                    window.location.href = '/pages/user/profile.html';
            }
        } else {
            showError(response.message || 'Login failed. Please check your credentials.');
        }
    } catch (error) {
        // Extract the actual error message from the JSON response
        showError('Incorrect email or password. Please try again.');
    }
});