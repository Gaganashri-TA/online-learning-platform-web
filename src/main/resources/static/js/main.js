// Mobile Menu Toggle
const hamburger = document.querySelector('.hamburger');
const navLinks = document.querySelector('.nav-links');

if (hamburger) {
    hamburger.addEventListener('click', () => {
        navLinks.classList.toggle('active');
    });
}

// Close menu when clicking a link
document.querySelectorAll('.nav-links a').forEach(link => {
    link.addEventListener('click', () => {
        navLinks.classList.remove('active');
    });
});

// Register Form Validation
const registerForm = document.getElementById('registerForm');
if (registerForm) {
    registerForm.addEventListener('submit', function(e) {
        let isValid = true;
        
        const username = document.getElementById('username');
        const usernameError = document.getElementById('usernameError');
        if (username.value.trim().length < 3) {
            usernameError.textContent = 'Username must be at least 3 characters';
            isValid = false;
        } else {
            usernameError.textContent = '';
        }
        
        const email = document.getElementById('email');
        const emailError = document.getElementById('emailError');
        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!emailRegex.test(email.value)) {
            emailError.textContent = 'Enter a valid email address';
            isValid = false;
        } else {
            emailError.textContent = '';
        }
        
        const password = document.getElementById('password');
        const passwordError = document.getElementById('passwordError');
        if (password.value.length < 6) {
            passwordError.textContent = 'Password must be at least 6 characters';
            isValid = false;
        } else {
            passwordError.textContent = '';
        }
        
        const confirmPassword = document.getElementById('confirmPassword');
        const confirmError = document.getElementById('confirmError');
        if (confirmPassword.value !== password.value) {
            confirmError.textContent = 'Passwords do not match';
            isValid = false;
        } else {
            confirmError.textContent = '';
        }
        
        if (!isValid) {
            e.preventDefault();
        }
    });
}

// Mock lessons data for demo
const lessonsData = {
    1: [
        { title: "Introduction to Java", completed: false },
        { title: "Variables and Data Types", completed: false },
        { title: "Control Flow Statements", completed: false },
        { title: "Object Oriented Programming", completed: false }
    ],
    2: [
        { title: "Spring Boot Setup", completed: false },
        { title: "Creating REST APIs", completed: false },
        { title: "Database Integration", completed: false }
    ],
    3: [
        { title: "Python Basics", completed: false },
        { title: "NumPy Fundamentals", completed: false },
        { title: "Data Visualization", completed: false }
    ]
};

// Load lessons and handle progress
function loadLessons() {
    const enrolledCards = document.querySelectorAll('.enrolled-card');
    enrolledCards.forEach((card, index) => {
        const courseTitle = card.querySelector('h3').innerText;
        let courseId = 0;
        
        if (courseTitle.includes('Java')) courseId = 1;
        else if (courseTitle.includes('Spring')) courseId = 2;
        else if (courseTitle.includes('Python')) courseId = 3;
        else courseId = 1;
        
        const lessons = lessonsData[courseId] || lessonsData[1];
        const lessonsContainer = document.getElementById(`lessons-${index}`);
        
        if (lessonsContainer) {
            let completedCount = 0;
            let lessonHTML = '<ul class="lesson-list-ul">';
            lessons.forEach((lesson, lessonIndex) => {
                const savedCompleted = localStorage.getItem(`lesson_${courseId}_${lessonIndex}`) === 'true';
                if (savedCompleted) {
                    lesson.completed = true;
                    completedCount++;
                }
                lessonHTML += `
                    <li>
                        <label>
                            <input type="checkbox" class="lesson-checkbox" 
                                   data-course="${courseId}" 
                                   data-lesson="${lessonIndex}"
                                   ${savedCompleted ? 'checked' : ''}>
                            <span ${savedCompleted ? 'style="text-decoration: line-through;"' : ''}>${lesson.title}</span>
                        </label>
                    </li>
                `;
            });
            lessonHTML += '</ul>';
            lessonsContainer.innerHTML = lessonHTML;
            
            const totalLessons = lessons.length;
            const progressPercent = (completedCount / totalLessons) * 100;
            
            const progressFill = document.getElementById(`progress-fill-${index}`);
            const progressPercentSpan = document.getElementById(`progress-${index}`);
            
            if (progressFill) progressFill.style.width = `${progressPercent}%`;
            if (progressPercentSpan) progressPercentSpan.innerText = `${Math.round(progressPercent)}%`;
            
            // Save progress to localStorage
            localStorage.setItem(`course_${courseId}_progress`, progressPercent);
        }
    });
    
    // Add event listeners to checkboxes
    document.querySelectorAll('.lesson-checkbox').forEach(checkbox => {
        checkbox.addEventListener('change', function() {
            const courseId = this.dataset.course;
            const lessonIndex = this.dataset.lesson;
            const isChecked = this.checked;
            
            localStorage.setItem(`lesson_${courseId}_${lessonIndex}`, isChecked);
            
            // Update progress for this course
            const lessons = lessonsData[courseId];
            let completedCount = 0;
            lessons.forEach((_, idx) => {
                if (localStorage.getItem(`lesson_${courseId}_${idx}`) === 'true') {
                    completedCount++;
                }
            });
            
            const progressPercent = (completedCount / lessons.length) * 100;
            localStorage.setItem(`course_${courseId}_progress`, progressPercent);
            
            // Find and update the progress bar for this course
            const enrolledCards = document.querySelectorAll('.enrolled-card');
            enrolledCards.forEach((card, idx) => {
                const cardTitle = card.querySelector('h3').innerText;
                let cardCourseId = 0;
                if (cardTitle.includes('Java')) cardCourseId = 1;
                else if (cardTitle.includes('Spring')) cardCourseId = 2;
                else if (cardTitle.includes('Python')) cardCourseId = 3;
                
                if (cardCourseId == courseId) {
                    const progressFill = document.getElementById(`progress-fill-${idx}`);
                    const progressPercentSpan = document.getElementById(`progress-${idx}`);
                    if (progressFill) progressFill.style.width = `${progressPercent}%`;
                    if (progressPercentSpan) progressPercentSpan.innerText = `${Math.round(progressPercent)}%`;
                    
                    // Update lesson text style
                    const lessonSpan = this.parentElement.querySelector('span');
                    if (isChecked) {
                        lessonSpan.style.textDecoration = 'line-through';
                    } else {
                        lessonSpan.style.textDecoration = 'none';
                    }
                }
            });
            
            // Check if course is completed (100%)
            if (progressPercent === 100) {
                setTimeout(() => {
                    if (confirm('Congratulations! You have completed this course! Would you like to generate your certificate?')) {
                        generateCertificate(courseId);
                    }
                }, 500);
            }
        });
    });
}

// Generate certificate
function generateCertificate(courseId) {
    const courseNames = {
        1: "Java Masterclass",
        2: "Spring Boot & Microservices",
        3: "Python for Data Science"
    };
    
    const courseName = courseNames[courseId] || "Course";
    const userName = document.querySelector('.navbar .nav-links li:last-child a')?.innerText || "Student";
    
    const certificateHTML = `
        <div class="certificate-modal">
            <div class="certificate-content">
                <div class="certificate">
                    <h1>Certificate of Completion</h1>
                    <p>This certificate is proudly presented to</p>
                    <h2>${userName}</h2>
                    <p>for successfully completing the course</p>
                    <h3>${courseName}</h3>
                    <p>with a score of 100%</p>
                    <p>Date: ${new Date().toLocaleDateString()}</p>
                    <button class="btn-close-cert" onclick="closeCertificate()">Close</button>
                </div>
            </div>
        </div>
    `;
    
    // Add certificate modal to body
    const modal = document.createElement('div');
    modal.innerHTML = certificateHTML;
    document.body.appendChild(modal);
    
    // Add styles for certificate
    const style = document.createElement('style');
    style.textContent = `
        .certificate-modal {
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: rgba(0,0,0,0.8);
            display: flex;
            justify-content: center;
            align-items: center;
            z-index: 2000;
        }
        .certificate-content {
            background: white;
            padding: 40px;
            border-radius: 12px;
            text-align: center;
            max-width: 500px;
        }
        .certificate {
            border: 10px double var(--primary);
            padding: 30px;
        }
        .certificate h1 {
            color: var(--primary);
            margin-bottom: 20px;
        }
        .btn-close-cert {
            margin-top: 20px;
            padding: 10px 20px;
            background: var(--primary);
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
        }
    `;
    document.head.appendChild(style);
}

// Close certificate modal
function closeCertificate() {
    const modal = document.querySelector('.certificate-modal');
    if (modal) modal.remove();
}

// Category filter functionality
const categoryFilter = document.getElementById('categoryFilter');
if (categoryFilter) {
    categoryFilter.addEventListener('change', function() {
        const category = this.value;
        if (category === 'all') {
            window.location.href = '/courses';
        } else {
            window.location.href = `/courses?category=${category}`;
        }
    });
}

// Load lessons when page loads
document.addEventListener('DOMContentLoaded', function() {
    if (window.location.pathname.includes('my-courses')) {
        loadLessons();
    }
});

// Search form styling
const searchInput = document.querySelector('.search-input');
if (searchInput) {
    searchInput.addEventListener('keypress', function(e) {
        if (e.key === 'Enter') {
            this.form.submit();
        }
    });
}