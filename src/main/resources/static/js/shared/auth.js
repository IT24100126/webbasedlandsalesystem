function isLoggedIn() {
    return sessionStorage.getItem('currentUser') !== null;
}

function getCurrentUser() {
    const userStr = sessionStorage.getItem('currentUser');
    return userStr ? JSON.parse(userStr) : null;
}

function saveLoginData(user) {
    sessionStorage.setItem('currentUser', JSON.stringify(user));
}

function logout() {
    sessionStorage.removeItem('currentUser');
    window.location.href = '/pages/user/login.html';
}

function getUserRole() {
    const user = getCurrentUser();
    return user ? user.role : null;
}

function isAdmin() {
    return getUserRole() === 'ADMIN';
}

function isBuyer() {
    return getUserRole() === 'BUYER';
}

function isSeller() {
    return getUserRole() === 'SELLER';
}

function requireAuth() {
    if (!isLoggedIn()) {
        window.location.href = '/pages/user/login.html';
    }
}

function requireAdmin() {
    if (!isLoggedIn() || !isAdmin()) {
        alert('Access denied. Admin only.');
        window.location.href = '/pages/user/login.html';
    }
}

function goToDashboard() {
    const role = getUserRole();
    switch(role) {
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
            window.location.href = '/pages/user/login.html';
    }
}