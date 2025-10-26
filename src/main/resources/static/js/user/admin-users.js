requireAdmin();

async function loadUsers() {
    try {
        const users = await UserAPI.getAllUsers();
        displayUsers(users);
        document.getElementById('loading').style.display = 'none';
        document.getElementById('usersTable').style.display = 'table';
    } catch (error) {
        document.getElementById('loading').style.display = 'none';
        showError('Failed to load users: ' + error.message);
    }
}

function displayUsers(users) {
    const tbody = document.getElementById('usersTableBody');
    tbody.innerHTML = '';

    users.forEach(user => {
        const row = document.createElement('tr');
        row.innerHTML = `
            <td>${user.userId}</td>
            <td>${user.firstName} ${user.lastName}</td>
            <td>${user.email}</td>
            <td>${user.phoneNumber || 'N/A'}</td>
            <td><span style="padding: 5px 10px; background: ${user.role === 'ADMIN' ? '#ef4444' : user.role === 'SELLER' ? '#f59e0b' : '#10b981'}; color: white; border-radius: 5px; font-size: 12px;">${user.role}</span></td>
            <td>${user.isActive ? '<span style="color: #10b981;">✓ Active</span>' : '<span style="color: #ef4444;">✗ Blocked</span>'}</td>
            <td>${user.isVerified ? '<span style="color: #10b981;">✓ Yes</span>' : '<span style="color: #f59e0b;">✗ No</span>'}</td>
            <td>
                ${!user.isVerified ? `<button onclick="verifyUser(${user.userId})" class="btn-small">Verify</button>` : ''}
                <button onclick="viewUser(${user.userId})" class="btn-small">View</button>
                <button onclick="toggleStatus(${user.userId})" class="btn-small" style="background: ${user.isActive ? '#f59e0b' : '#10b981'};">${user.isActive ? 'Block' : 'Unblock'}</button>
                ${user.role !== 'ADMIN' ? `<button onclick="deleteUser(${user.userId})" class="btn-small btn-danger">Delete</button>` : ''}
            </td>
        `;
        tbody.appendChild(row);
    });
}

async function verifyUser(userId) {
    if (!confirm('Verify this user?')) return;

    try {
        await UserAPI.verifyUser(userId);
        alert('User verified successfully');
        loadUsers();
    } catch (error) {
        alert('Failed to verify user: ' + error.message);
    }
}

function viewUser(userId) {
    alert('View user details - Feature will be implemented');
}

async function toggleStatus(userId) {
    if (!confirm('Toggle user status (Block/Unblock)?')) return;

    try {
        await UserAPI.toggleStatus(userId);
        alert('User status updated');
        loadUsers();
    } catch (error) {
        alert('Failed to update status: ' + error.message);
    }
}

async function deleteUser(userId) {
    if (!confirm('Are you sure you want to delete this user? This cannot be undone.')) return;

    try {
        const response = await UserAPI.deleteUser(userId);

        if (response && response.success) {
            alert('User deleted successfully');
            loadUsers();
        } else {
            alert('Failed to delete user: ' + (response.message || 'Unknown error'));
        }
    } catch (error) {
        console.error('Delete error:', error);
        alert('Failed to delete user. Please try again.');
    }
}

window.addEventListener('DOMContentLoaded', loadUsers);