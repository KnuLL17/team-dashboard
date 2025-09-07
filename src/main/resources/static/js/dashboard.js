// Dashboard-specific JavaScript

document.addEventListener('DOMContentLoaded', function() {
    // Load dashboard stats via API if needed
    loadDashboardStats();
    
    // Set up auto-refresh for dashboard (every 5 minutes)
    setInterval(loadDashboardStats, 300000);
    
    // Initialize dashboard charts
    initializeDashboardCharts();
});

function loadDashboardStats() {
    // Show loading state
    const statsContainers = document.querySelectorAll('.stat-number');
    statsContainers.forEach(container => {
        container.innerHTML = '<span class="loading-spinner"></span>';
    });
    
    // Simulate API call (replace with actual API endpoint)
    setTimeout(() => {
        // This would be replaced with actual API call
        // api.get('/api/dashboard/stats', function(err, data) {
        //     if (err) {
        //         console.error('Error loading dashboard stats:', err);
        //         utils.showNotification('Failed to load dashboard statistics', 'danger');
        //         return;
        //     }
        //     
        //     // Update stats
        //     document.getElementById('totalProperties').textContent = data.totalProperties;
        //     document.getElementById('activeProperties').textContent = data.activeProperties;
        //     document.getElementById('pendingPayments').textContent = data.pendingPayments;
        //     document.getElementById('pendingQueries').textContent = data.pendingQueries;
        //     document.getElementById('pendingTasks').textContent = data.pendingTasks;
        // });
        
        // Simulated data
        document.querySelectorAll('#totalProperties').forEach(el => {
            el.textContent = Math.floor(Math.random() * 50) + 20;
        });
        document.querySelectorAll('#activeProperties').forEach(el => {
            el.textContent = Math.floor(Math.random() * 40) + 15;
        });
        document.querySelectorAll('#pendingPayments').forEach(el => {
            el.textContent = Math.floor(Math.random() * 10) + 5;
        });
        document.querySelectorAll('#pendingQueries').forEach(el => {
            el.textContent = Math.floor(Math.random() * 8) + 3;
        });
        document.querySelectorAll('#pendingTasks').forEach(el => {
            el.textContent = Math.floor(Math.random() * 12) + 4;
        });
    }, 1000);
}

function initializeDashboardCharts() {
    // Initialize additional dashboard charts if needed
    
    // Property type distribution chart
    const propertyTypeCtx = document.getElementById('propertyTypeChart');
    if (propertyTypeCtx) {
        new Chart(propertyTypeCtx, {
            type: 'pie',
            data: {
                labels: ['Apartments', 'Houses', 'Commercial'],
                datasets: [{
                    data: [45, 30, 25],
                    backgroundColor: ['#4e73df', '#1cc88a', '#36b9cc'],
                    borderWidth: 1
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: {
                        position: 'bottom'
                    }
                }
            }
        });
    }
    
    // Occupancy rate chart
    const occupancyCtx = document.getElementById('occupancyChart');
    if (occupancyCtx) {
        new Chart(occupancyCtx, {
            type: 'bar',
            data: {
                labels: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun'],
                datasets: [{
                    label: 'Occupancy Rate (%)',
                    data: [85, 78, 90, 88, 92, 95],
                    backgroundColor: 'rgba(78, 115, 223, 0.8)',
                    borderColor: 'rgba(78, 115, 223, 1)',
                    borderWidth: 1
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                scales: {
                    y: {
                        beginAtZero: true,
                        max: 100,
                        ticks: {
                            callback: function(value) {
                                return value + '%';
                            }
                        }
                    }
                }
            }
        });
    }
}

// Refresh dashboard data
function refreshDashboard() {
    loadDashboardStats();
    utils.showNotification('Dashboard data refreshed', 'info');
}