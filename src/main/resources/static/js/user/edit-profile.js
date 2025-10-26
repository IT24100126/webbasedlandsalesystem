requireAuth();

window.addEventListener('DOMContentLoaded', () => {
    const user = getCurrentUser();

    if (user) {
        document.getElementById('firstName').value = user.firstName;
        document.getElementById('lastName').value = user.lastName;
        document.getElementById('phoneNumber').value = user.phoneNumber || '';
        document.getElementById('address').value = user.address || '';
        document.getElementById('bio').value = user.bio || '';
    }
});

document.getElementById('editProfileForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    hideError();

    const user = getCurrentUser();

    const updatedData = {
        firstName: document.getElementById('firstName').value,
        lastName: document.getElementById('lastName').value,
        phoneNumber: document.getElementById('phoneNumber').value,
        address: document.getElementById('address').value,
        bio: document.getElementById('bio').value
    };

    try {
        const response = await UserAPI.updateUser(user.userId, updatedData);

        // Update stored user data
        saveLoginData(response);

        showSuccess('Profile updated successfully!');

        setTimeout(() => {
            window.location.href = '/pages/user/profile.html';
        }, 2000);

    } catch (error) {
        showError(error.message || 'Failed to update profile.');
    }
});