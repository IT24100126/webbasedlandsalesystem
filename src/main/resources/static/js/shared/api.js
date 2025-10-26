// Make sure API_BASE_URL is available from config.js
console.log('API.js loaded, base URL:', API_BASE_URL);

async function apiCall(endpoint, method = 'GET', data = null) {
    const headers = {
        'Content-Type': 'application/json'
    };

    const config = {
        method: method,
        headers: headers
    };

    if (data && method !== 'GET') {
        config.body = JSON.stringify(data);
    }

    try {
        const response = await fetch(`${API_BASE_URL}${endpoint}`, config);

        if (!response.ok) {
            const error = await response.text();
            throw new Error(error || 'Request failed');
        }

        return await response.json();
    } catch (error) {
        console.error('API Error:', error);
        throw error;
    }
}

// Define UserAPI in global scope
window.UserAPI = {
    register: (userData) => apiCall('/users/register', 'POST', userData),
    login: (credentials) => apiCall('/auth/login', 'POST', credentials),
    getAllUsers: () => apiCall('/users', 'GET'),
    getUserById: (id) => apiCall(`/users/${id}`, 'GET'),
    updateUser: (id, userData) => apiCall(`/users/${id}`, 'PUT', userData),
    deleteUser: (id) => apiCall(`/users/${id}`, 'DELETE'),
    verifyUser: (id) => apiCall(`/users/${id}/verify`, 'PUT'),
    toggleStatus: (id) => apiCall(`/users/${id}/toggle-status`, 'PUT'),
    deleteSelfAccount: (userId) => apiCall(`/users/me/delete?userId=${userId}`, 'DELETE')
};

console.log('UserAPI defined:', window.UserAPI);