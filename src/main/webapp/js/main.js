/* ============================================
   Hospital Appointment System - Main JavaScript
   ============================================ */

// Navbar scroll effect
window.addEventListener('scroll', () => {
    const navbar = document.getElementById('navbar');
    if (navbar) {
        navbar.classList.toggle('scrolled', window.scrollY > 50);
    }
});

// FAQ Toggle
function toggleFaq(element) {
    const item = element.parentElement;
    const answer = item.querySelector('.faq-answer');
    const isActive = item.classList.contains('active');
    
    document.querySelectorAll('.faq-item').forEach(faq => {
        faq.classList.remove('active');
        faq.querySelector('.faq-answer').style.maxHeight = '0';
    });
    
    if (!isActive) {
        item.classList.add('active');
        answer.style.maxHeight = answer.scrollHeight + 'px';
    }
}

// Password visibility toggle
function togglePassword(inputId) {
    const input = document.getElementById(inputId);
    const icon = input.parentElement.querySelector('.toggle-password i');
    if (input.type === 'password') {
        input.type = 'text';
        icon.classList.replace('fa-eye', 'fa-eye-slash');
    } else {
        input.type = 'password';
        icon.classList.replace('fa-eye-slash', 'fa-eye');
    }
}

// Toast notifications
function showToast(type, title, message) {
    const container = document.getElementById('toast-container') || createToastContainer();
    const icons = { success: 'fa-check-circle', error: 'fa-times-circle', warning: 'fa-exclamation-triangle', info: 'fa-info-circle' };
    
    const toast = document.createElement('div');
    toast.className = `toast ${type}`;
    toast.innerHTML = `
        <i class="fas ${icons[type]} toast-icon"></i>
        <div class="toast-content">
            <h5>${title}</h5>
            <p>${message}</p>
        </div>
        <button class="toast-close" onclick="this.parentElement.remove()"><i class="fas fa-times"></i></button>
    `;
    container.appendChild(toast);
    setTimeout(() => toast.remove(), 5000);
}

function createToastContainer() {
    const container = document.createElement('div');
    container.id = 'toast-container';
    container.className = 'toast-container';
    document.body.appendChild(container);
    return container;
}

// Modal functions
function openModal(modalId) {
    document.getElementById(modalId).classList.add('active');
    document.body.style.overflow = 'hidden';
}

function closeModal(modalId) {
    document.getElementById(modalId).classList.remove('active');
    document.body.style.overflow = '';
}

// Close modal on overlay click
document.addEventListener('click', (e) => {
    if (e.target.classList.contains('modal-overlay')) {
        e.target.classList.remove('active');
        document.body.style.overflow = '';
    }
});

// Sidebar toggle
function toggleSidebar() {
    const sidebar = document.querySelector('.sidebar');
    if (sidebar) sidebar.classList.toggle('collapsed');
}

// Mobile sidebar toggle
function toggleMobileSidebar() {
    const sidebar = document.querySelector('.sidebar');
    if (sidebar) sidebar.classList.toggle('active');
}

// Notification panel toggle
function toggleNotifications() {
    const panel = document.getElementById('notification-panel');
    if (panel) panel.classList.toggle('active');
}

// Dark mode toggle
function toggleDarkMode() {
    document.body.classList.toggle('dark-mode');
    const isDark = document.body.classList.contains('dark-mode');
    localStorage.setItem('darkMode', isDark);
    showToast('info', 'Theme Changed', isDark ? 'Dark mode enabled' : 'Light mode enabled');
}

// Load dark mode preference
if (localStorage.getItem('darkMode') === 'true') {
    document.body.classList.add('dark-mode');
}

// Booking Wizard
let currentStep = 1;
const totalSteps = 4;

function nextStep() {
    if (currentStep < totalSteps) {
        document.querySelector(`.wizard-step[data-step="${currentStep}"]`).classList.remove('active');
        document.querySelector(`.wizard-step[data-step="${currentStep}"]`).classList.add('completed');
        currentStep++;
        document.querySelector(`.wizard-step[data-step="${currentStep}"]`).classList.add('active');
        updateWizardContent();
    }
}

function prevStep() {
    if (currentStep > 1) {
        document.querySelector(`.wizard-step[data-step="${currentStep}"]`).classList.remove('active');
        currentStep--;
        document.querySelector(`.wizard-step[data-step="${currentStep}"]`).classList.remove('completed');
        document.querySelector(`.wizard-step[data-step="${currentStep}"]`).classList.add('active');
        updateWizardContent();
    }
}

function updateWizardContent() {
    document.querySelectorAll('.wizard-page').forEach(page => page.style.display = 'none');
    const activePage = document.querySelector(`.wizard-page[data-page="${currentStep}"]`);
    if (activePage) activePage.style.display = 'block';
    
    const prevBtn = document.getElementById('prev-btn');
    const nextBtn = document.getElementById('next-btn');
    if (prevBtn) prevBtn.style.display = currentStep === 1 ? 'none' : 'inline-flex';
    if (nextBtn) {
        nextBtn.innerHTML = currentStep === totalSteps ? '<i class="fas fa-check"></i> Confirm Booking' : 'Next <i class="fas fa-arrow-right"></i>';
        if (currentStep === totalSteps) nextBtn.onclick = confirmBooking;
    }
}

function selectTimeSlot(element) {
    document.querySelectorAll('.time-slot').forEach(slot => slot.classList.remove('selected'));
    element.classList.add('selected');
}

function selectDepartment(element) {
    document.querySelectorAll('.department-option').forEach(opt => opt.classList.remove('selected'));
    element.classList.add('selected');
}

function selectDoctor(element) {
    document.querySelectorAll('.doctor-option').forEach(opt => opt.classList.remove('selected'));
    element.classList.add('selected');
}

function confirmBooking() {
    showToast('success', 'Booking Confirmed!', 'Your appointment has been scheduled successfully. Check your email for details.');
    setTimeout(() => window.location.href = 'patient-dashboard.html', 2000);
}

// Search filter
function filterTable(inputId, tableId) {
    const filter = document.getElementById(inputId).value.toLowerCase();
    const table = document.getElementById(tableId);
    if (!table) return;
    const rows = table.querySelectorAll('tbody tr');
    rows.forEach(row => {
        const text = row.textContent.toLowerCase();
        row.style.display = text.includes(filter) ? '' : 'none';
    });
}

// Animate stats counter
function animateCounters() {
    document.querySelectorAll('.stat-card h3').forEach(counter => {
        const text = counter.textContent;
        const match = text.match(/(\d+)/);
        if (!match) return;
        const target = parseInt(match[0]);
        const suffix = text.replace(/\d+/, '');
        let current = 0;
        const increment = target / 50;
        const timer = setInterval(() => {
            current += increment;
            if (current >= target) {
                counter.textContent = text;
                clearInterval(timer);
            } else {
                counter.textContent = Math.floor(current) + suffix;
            }
        }, 30);
    });
}

// Intersection Observer for animations
const observer = new IntersectionObserver((entries) => {
    entries.forEach(entry => {
        if (entry.isIntersecting) {
            entry.target.style.opacity = '1';
            entry.target.style.transform = 'translateY(0)';
            if (entry.target.classList.contains('stats-section')) animateCounters();
        }
    });
}, { threshold: 0.1 });

document.querySelectorAll('.stat-card, .department-card, .doctor-card, .testimonial-card').forEach(el => {
    el.style.opacity = '0';
    el.style.transform = 'translateY(20px)';
    el.style.transition = 'all 0.6s ease';
    observer.observe(el);
});

// Calendar widget
function generateCalendar() {
    const calendarDays = document.getElementById('calendar-days');
    if (!calendarDays) return;
    const today = new Date();
    const daysInMonth = new Date(today.getFullYear(), today.getMonth() + 1, 0).getDate();
    const firstDay = new Date(today.getFullYear(), today.getMonth(), 1).getDay();
    
    calendarDays.innerHTML = '';
    for (let i = 0; i < firstDay; i++) {
        calendarDays.innerHTML += '<div class="day"></div>';
    }
    for (let day = 1; day <= daysInMonth; day++) {
        const isToday = day === today.getDate();
        const hasEvent = [5, 12, 18, 25].includes(day);
        calendarDays.innerHTML += `<div class="day${isToday ? ' today' : ''}${hasEvent ? ' has-event' : ''}">${day}</div>`;
    }
}

// Initialize
document.addEventListener('DOMContentLoaded', () => {
    generateCalendar();
    if (document.querySelector('.wizard-steps')) updateWizardContent();
});
