requireAuth();

// Load user profile data
window.addEventListener('DOMContentLoaded', () => {
    const user = getCurrentUser();

    if (user) {
        document.getElementById('userName').textContent = `${user.firstName} ${user.lastName}`;
        document.getElementById('userEmail').textContent = user.email;
        document.getElementById('userPhone').textContent = user.phoneNumber || 'Not provided';
        document.getElementById('userAddress').textContent = user.address || 'Not provided';
        document.getElementById('userRole').textContent = user.role;
        document.getElementById('userStatus').textContent = user.isActive ? 'Active' : 'Inactive';
    }
});

// Make function globally accessible by attaching to window
window.confirmDeleteAccount = async function() {
    const user = getCurrentUser();

    if (!user || !user.userId) {
        alert('User session not found. Please login again.');
        return;
    }

    console.log('Delete function called for userId:', user.userId);

    const confirmMessage = '⚠️ WARNING: This will permanently delete your account and all associated data.\n\nThis action cannot be undone!\n\nType "DELETE" to confirm:';

    const userInput = prompt(confirmMessage);

    if (userInput === 'DELETE') {
        console.log('User confirmed deletion');
        try {
            console.log('Calling API...');
            const response = await UserAPI.deleteSelfAccount(user.userId);
            console.log('API Response:', response);

            if (response && response.success) {
                alert('Your account has been permanently deleted.');
                localStorage.removeItem('currentUser');
                window.location.href = '/index.html';
            } else {
                alert('Failed to delete account: ' + (response.message || 'Unknown error'));
            }

        } catch (error) {
            console.error('Delete error:', error);
            alert('Error: ' + error.message);
        }
    } else if (userInput !== null) {
        alert('Account deletion cancelled. You must type "DELETE" exactly to confirm.');
    }
};