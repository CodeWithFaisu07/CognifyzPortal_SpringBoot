// public/js/validation.js
// Client-side validation for registration form (Task 2 & 4)

// Show or hide a field error message
function setError(fieldId, errId, message) {
  const field = document.getElementById(fieldId);
  const errEl = document.getElementById(errId);
  if (!field || !errEl) return;

  if (message) {
    field.classList.add('is-invalid');
    field.classList.remove('is-valid');
    errEl.textContent = message;
  } else {
    field.classList.remove('is-invalid');
    field.classList.add('is-valid');
    errEl.textContent = '';
  }
}

// Validate name field
function validateName() {
  const val = document.getElementById('name').value.trim();
  if (!val) return setError('name', 'nameErr', 'Name is required.');
  if (val.length < 2) return setError('name', 'nameErr', 'Name must be at least 2 characters.');
  if (!/^[a-zA-Z\s]+$/.test(val)) return setError('name', 'nameErr', 'Name should contain letters only.');
  setError('name', 'nameErr', '');
  return true;
}

// Validate email field
function validateEmail() {
  const val = document.getElementById('email').value.trim();
  const re = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
  if (!val) return setError('email', 'emailErr', 'Email is required.');
  if (!re.test(val)) return setError('email', 'emailErr', 'Enter a valid email address.');
  setError('email', 'emailErr', '');
  return true;
}

// Validate phone - 10-digit Indian mobile
function validatePhone() {
  const val = document.getElementById('phone').value.trim();
  if (!val) return setError('phone', 'phoneErr', 'Phone number is required.');
  if (!/^[6-9]\d{9}$/.test(val)) return setError('phone', 'phoneErr', 'Enter a valid 10-digit mobile number.');
  setError('phone', 'phoneErr', '');
  return true;
}

// Validate branch selection
function validateBranch() {
  const val = document.getElementById('branch').value;
  if (!val) return setError('branch', 'branchErr', 'Please select your branch.');
  setError('branch', 'branchErr', '');
  return true;
}

// Validate year selection
function validateYear() {
  const val = document.getElementById('year').value;
  if (!val) return setError('year', 'yearErr', 'Please select your year.');
  setError('year', 'yearErr', '');
  return true;
}

// Password strength checker (Task 4)
function checkPasswordStrength(password) {
  let score = 0;
  if (password.length >= 8) score++;
  if (/[A-Z]/.test(password)) score++;
  if (/[a-z]/.test(password)) score++;
  if (/\d/.test(password)) score++;
  if (/[@$!%*?&]/.test(password)) score++;
  return score;
}

function updatePasswordUI(password) {
  const fill = document.getElementById('pwFill');
  const hint = document.getElementById('pwHint');
  if (!fill || !hint) return;

  const score = checkPasswordStrength(password);
  const pct = (score / 5) * 100;
  fill.style.width = pct + '%';

  if (score <= 1) {
    fill.style.background = '#e53e3e';
    hint.textContent = 'Very weak — keep going';
  } else if (score === 2) {
    fill.style.background = '#dd6b20';
    hint.textContent = 'Weak — add uppercase & symbols';
  } else if (score === 3) {
    fill.style.background = '#d69e2e';
    hint.textContent = 'Fair — almost there';
  } else if (score === 4) {
    fill.style.background = '#38a169';
    hint.textContent = 'Good — add a special character';
  } else {
    fill.style.background = '#276749';
    hint.textContent = '✓ Strong password';
  }
}

function validatePassword() {
  const val = document.getElementById('password').value;
  if (!val) return setError('password', 'passwordErr', 'Password is required.');

  const re = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}$/;
  if (!re.test(val)) {
    return setError('password', 'passwordErr', 'Must be 8+ chars with uppercase, lowercase, number & special char (@$!%*?&).');
  }

  setError('password', 'passwordErr', '');
  return true;
}

// Show/hide password toggle
function togglePassword() {
  const pw = document.getElementById('password');
  pw.type = pw.type === 'password' ? 'text' : 'password';
}

// Attach live listeners once DOM is ready
document.addEventListener('DOMContentLoaded', () => {
  const nameEl = document.getElementById('name');
  const emailEl = document.getElementById('email');
  const phoneEl = document.getElementById('phone');
  const branchEl = document.getElementById('branch');
  const yearEl = document.getElementById('year');
  const passwordEl = document.getElementById('password');
  const form = document.getElementById('registrationForm');

  if (nameEl) nameEl.addEventListener('blur', validateName);
  if (emailEl) emailEl.addEventListener('blur', validateEmail);
  if (phoneEl) phoneEl.addEventListener('blur', validatePhone);
  if (branchEl) branchEl.addEventListener('change', validateBranch);
  if (yearEl) yearEl.addEventListener('change', validateYear);

  if (passwordEl) {
    passwordEl.addEventListener('input', () => {
      updatePasswordUI(passwordEl.value);
    });
    passwordEl.addEventListener('blur', validatePassword);
  }

  // Block submission if client-side errors exist
  if (form) {
    form.addEventListener('submit', (e) => {
      const checks = [
        validateName(),
        validateEmail(),
        validatePhone(),
        validateBranch(),
        validateYear(),
        validatePassword()
      ];

      if (checks.some(c => !c)) {
        e.preventDefault();
        // Scroll to first error
        const firstErr = form.querySelector('.is-invalid');
        if (firstErr) firstErr.scrollIntoView({ behavior: 'smooth', block: 'center' });
      }
    });
  }
});
