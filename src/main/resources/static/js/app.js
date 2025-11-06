// API Base URL
const API_BASE_URL = '/api/tasks';

// State
let tasks = [];
let editingTaskId = null;

// DOM Elements
const taskForm = document.getElementById('taskForm');
const taskList = document.getElementById('taskList');
const emptyState = document.getElementById('emptyState');
const messageContainer = document.getElementById('messageContainer');
const formTitle = document.getElementById('formTitle');
const submitBtn = document.getElementById('submitBtn');
const cancelBtn = document.getElementById('cancelBtn');
const filterStatus = document.getElementById('filterStatus');
const sortBy = document.getElementById('sortBy');

// Form inputs
const taskIdInput = document.getElementById('taskId');
const titleInput = document.getElementById('title');
const descriptionInput = document.getElementById('description');
const statusInput = document.getElementById('status');
const priorityInput = document.getElementById('priority');
const dueDateInput = document.getElementById('dueDate');

// Character counters
const titleCount = document.getElementById('titleCount');
const descriptionCount = document.getElementById('descriptionCount');

// Initialize app
document.addEventListener('DOMContentLoaded', () => {
    loadTasks();
    setupEventListeners();
    setupCharacterCounters();
});

// Setup event listeners
function setupEventListeners() {
    taskForm.addEventListener('submit', handleFormSubmit);
    cancelBtn.addEventListener('click', resetForm);
    filterStatus.addEventListener('change', filterAndRenderTasks);
    sortBy.addEventListener('change', filterAndRenderTasks);
}

// Setup character counters
function setupCharacterCounters() {
    titleInput.addEventListener('input', () => {
        updateCharacterCount(titleInput, titleCount, 100);
    });
    
    descriptionInput.addEventListener('input', () => {
        updateCharacterCount(descriptionInput, descriptionCount, 500);
    });
}

function updateCharacterCount(input, counter, max) {
    const length = input.value.length;
    counter.textContent = `${length}/${max}`;
    
    if (length > max * 0.9) {
        counter.style.color = '#dc3545';
    } else if (length > max * 0.7) {
        counter.style.color = '#ffc107';
    } else {
        counter.style.color = '#666';
    }
}

// Load all tasks
async function loadTasks() {
    try {
        const response = await fetch(API_BASE_URL);
        if (!response.ok) {
            throw new Error('Failed to load tasks');
        }
        tasks = await response.json();
        filterAndRenderTasks();
    } catch (error) {
        showMessage('Error loading tasks: ' + error.message, 'error');
    }
}

// Filter and render tasks
function filterAndRenderTasks() {
    let filteredTasks = [...tasks];
    
    // Filter by status
    const statusFilter = filterStatus.value;
    if (statusFilter) {
        filteredTasks = filteredTasks.filter(task => task.status === statusFilter);
    }
    
    // Sort tasks
    const sortOption = sortBy.value;
    filteredTasks.sort((a, b) => {
        switch (sortOption) {
            case 'dueDate':
                if (!a.dueDate) return 1;
                if (!b.dueDate) return -1;
                return new Date(a.dueDate) - new Date(b.dueDate);
            case 'status':
                const statusOrder = { 'TODO': 1, 'IN_PROGRESS': 2, 'DONE': 3 };
                return statusOrder[a.status] - statusOrder[b.status];
            case 'priority':
                const priorityOrder = { 'HIGH': 1, 'MEDIUM': 2, 'LOW': 3 };
                return priorityOrder[a.priority] - priorityOrder[b.priority];
            case 'created':
            default:
                // Most recently created first
                return new Date(b.created || 0) - new Date(a.created || 0);
        }
    });
    
    renderTasks(filteredTasks);
}

// Render tasks
function renderTasks(tasksToRender) {
    if (tasksToRender.length === 0) {
        taskList.innerHTML = '';
        emptyState.classList.remove('hidden');
    } else {
        emptyState.classList.add('hidden');
        taskList.innerHTML = tasksToRender.map(task => createTaskCard(task)).join('');
    }
}

// Create task card HTML
function createTaskCard(task) {
    const dueDate = task.dueDate ? new Date(task.dueDate).toLocaleDateString() : 'No due date';
    const description = task.description || 'No description';
    
    return `
        <div class="task-card">
            <div class="task-header">
                <h3 class="task-title">${escapeHtml(task.title)}</h3>
                <div class="task-badges">
                    <span class="badge status-${task.status}">${formatStatus(task.status)}</span>
                    <span class="badge priority-${task.priority}">${task.priority}</span>
                </div>
            </div>
            <p class="task-description">${escapeHtml(description)}</p>
            <div class="task-meta">
                <span>📅 ${dueDate}</span>
            </div>
            <div class="task-actions">
                <button class="btn btn-edit" onclick="editTask('${task.id}')">Edit</button>
                <button class="btn btn-delete" onclick="deleteTask('${task.id}')">Delete</button>
            </div>
        </div>
    `;
}

// Format status for display
function formatStatus(status) {
    return status.replace('_', ' ');
}

// Escape HTML to prevent XSS
function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}

// Handle form submission
async function handleFormSubmit(e) {
    e.preventDefault();
    
    // Validate form
    if (!validateForm()) {
        return;
    }
    
    const taskData = {
        title: titleInput.value.trim(),
        description: descriptionInput.value.trim() || null,
        status: statusInput.value,
        priority: priorityInput.value,
        dueDate: dueDateInput.value ? `${dueDateInput.value}T00:00:00` : null
    };
    
    try {
        if (editingTaskId) {
            // Update existing task
            taskData.id = editingTaskId;
            const response = await fetch(`${API_BASE_URL}/${editingTaskId}`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(taskData)
            });
            
            if (!response.ok) {
                const error = await response.json();
                throw new Error(error.message || 'Failed to update task');
            }
            
            showMessage('Task updated successfully!', 'success');
        } else {
            // Create new task
            const response = await fetch(API_BASE_URL, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(taskData)
            });
            
            if (!response.ok) {
                const error = await response.json();
                throw new Error(error.message || 'Failed to create task');
            }
            
            showMessage('Task created successfully!', 'success');
        }
        
        resetForm();
        await loadTasks();
    } catch (error) {
        showMessage('Error: ' + error.message, 'error');
    }
}

// Validate form
function validateForm() {
    let isValid = true;
    
    // Clear previous errors
    document.getElementById('titleError').textContent = '';
    document.getElementById('descriptionError').textContent = '';
    
    // Validate title
    const title = titleInput.value.trim();
    if (!title) {
        document.getElementById('titleError').textContent = 'Title is required';
        isValid = false;
    } else if (title.length > 100) {
        document.getElementById('titleError').textContent = 'Title must not exceed 100 characters';
        isValid = false;
    }
    
    // Validate description
    const description = descriptionInput.value.trim();
    if (description.length > 500) {
        document.getElementById('descriptionError').textContent = 'Description must not exceed 500 characters';
        isValid = false;
    }
    
    return isValid;
}

// Edit task
async function editTask(taskId) {
    try {
        const response = await fetch(`${API_BASE_URL}/${taskId}`);
        if (!response.ok) {
            throw new Error('Failed to load task');
        }
        
        const task = await response.json();
        
        // Populate form
        editingTaskId = taskId;
        taskIdInput.value = taskId;
        titleInput.value = task.title;
        descriptionInput.value = task.description || '';
        statusInput.value = task.status;
        priorityInput.value = task.priority;
        
        if (task.dueDate) {
            // Extract date part from ISO datetime
            dueDateInput.value = task.dueDate.split('T')[0];
        } else {
            dueDateInput.value = '';
        }
        
        // Update form UI
        formTitle.textContent = 'Edit Task';
        submitBtn.textContent = 'Update Task';
        cancelBtn.style.display = 'inline-block';
        
        // Update character counts
        updateCharacterCount(titleInput, titleCount, 100);
        updateCharacterCount(descriptionInput, descriptionCount, 500);
        
        // Scroll to form
        taskForm.scrollIntoView({ behavior: 'smooth' });
    } catch (error) {
        showMessage('Error loading task: ' + error.message, 'error');
    }
}

// Delete task
async function deleteTask(taskId) {
    if (!confirm('Are you sure you want to delete this task?')) {
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE_URL}/${taskId}`, {
            method: 'DELETE'
        });
        
        if (!response.ok) {
            throw new Error('Failed to delete task');
        }
        
        showMessage('Task deleted successfully!', 'success');
        await loadTasks();
    } catch (error) {
        showMessage('Error deleting task: ' + error.message, 'error');
    }
}

// Reset form
function resetForm() {
    editingTaskId = null;
    taskForm.reset();
    taskIdInput.value = '';
    
    // Reset form UI
    formTitle.textContent = 'Add New Task';
    submitBtn.textContent = 'Add Task';
    cancelBtn.style.display = 'none';
    
    // Clear errors
    document.getElementById('titleError').textContent = '';
    document.getElementById('descriptionError').textContent = '';
    
    // Reset character counts
    titleCount.textContent = '0/100';
    descriptionCount.textContent = '0/500';
    titleCount.style.color = '#666';
    descriptionCount.style.color = '#666';
}

// Show message
function showMessage(message, type) {
    messageContainer.textContent = message;
    messageContainer.className = `message-container ${type}`;
    messageContainer.classList.remove('hidden');
    
    // Auto-hide after 5 seconds
    setTimeout(() => {
        messageContainer.classList.add('hidden');
    }, 5000);
}
