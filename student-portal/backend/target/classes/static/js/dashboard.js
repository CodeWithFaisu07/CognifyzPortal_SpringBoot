/**
 * dashboard.js — Frontend JavaScript for Dashboard
 *
 * All Fetch API calls now hit Java Spring Boot REST endpoints:
 *   GET    /api/students         → StudentApiController.getAllStudents()
 *   POST   /api/students         → StudentApiController.createStudent()
 *   PUT    /api/students/{id}    → StudentApiController.updateStudent()
 *   DELETE /api/students/{id}    → StudentApiController.deleteStudent()
 *
 * Response format from Spring Boot:
 *   { success: true, message: "...", data: { ... } }
 *   { success: false, message: "...", errors: [ "...", "..." ] }
 */

// ── TASK 4: FILTER & SEARCH ──────────────────────────────────────

function filterStudents() {
  const search = document.getElementById('searchInput').value.toLowerCase();
  const branch = document.getElementById('branchFilter').value;
  const year   = document.getElementById('yearFilter').value;

  const rows = document.querySelectorAll('#tableBody .table-row');
  let visibleCount = 0;

  rows.forEach(row => {
    const name    = row.cells[1].textContent.toLowerCase();
    const email   = row.cells[2].textContent.toLowerCase();
    const rBranch = row.dataset.branch;
    const rYear   = row.dataset.year;

    const matchSearch = !search ||
        name.includes(search) || email.includes(search) ||
        rBranch.toLowerCase().includes(search);
    const matchBranch = !branch || rBranch === branch;
    const matchYear   = !year   || rYear === year;

    if (matchSearch && matchBranch && matchYear) {
      row.classList.remove('hidden');
      visibleCount++;
    } else {
      row.classList.add('hidden');
    }
  });

  const countEl = document.getElementById('recordCount');
  if (countEl) {
    countEl.textContent = visibleCount + ' record' + (visibleCount !== 1 ? 's' : '');
  }
}

function clearFilters() {
  document.getElementById('searchInput').value = '';
  document.getElementById('branchFilter').value = '';
  document.getElementById('yearFilter').value = '';
  filterStudents();
}

// ── API LOG ───────────────────────────────────────────────────────

function logEntry(method, url, status, body) {
  const log = document.getElementById('apiLog');
  if (!log) return;

  // Clear the "no calls yet" placeholder on first call
  const placeholder = log.querySelector('p');
  if (placeholder) placeholder.remove();

  const statusClass = (status >= 200 && status < 300) ? 'log-status-ok' : 'log-status-err';
  const time = new Date().toLocaleTimeString('en-IN');

  const entry = document.createElement('div');
  entry.className = 'log-entry';
  entry.innerHTML = `
    <span style="color:rgba(255,255,255,0.35)">[${time}]</span>
    <span class="log-method">${method}</span>
    <span style="color:#90cdf4">${url}</span>
    → <span class="${statusClass}">${status}</span><br/>
    <span style="color:rgba(255,255,255,0.5)">
      ${JSON.stringify(body, null, 0).substring(0, 220)}
    </span>
  `;
  log.prepend(entry);
}

function showMsg(text, type) {
  const el = document.getElementById('apiMsg');
  if (!el) return;
  el.textContent = text;
  el.className = 'api-response-msg ' + type;
  setTimeout(() => { el.textContent = ''; el.className = 'api-response-msg'; }, 4000);
}

// ── POST /api/students → Spring Boot: StudentApiController.createStudent() ──

async function apiCreateStudent() {
  const payload = {
    name:     document.getElementById('api_name').value.trim(),
    email:    document.getElementById('api_email').value.trim(),
    phone:    document.getElementById('api_phone').value.trim(),
    branch:   document.getElementById('api_branch').value,
    year:     parseInt(document.getElementById('api_year').value) || null,
    activity: document.getElementById('api_activity').value.trim(),
    password: document.getElementById('api_password').value
  };

  if (!payload.name || !payload.email || !payload.phone || !payload.branch || !payload.year) {
    showMsg('Please fill in all required fields.', 'error');
    return;
  }

  try {
    const res = await fetch('/api/students', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });

    const data = await res.json();
    logEntry('POST', '/api/students', res.status, data);

    if (data.success) {
      showMsg('✓ Student added! ID: #' + data.data.id, 'success');
      addRowToTable(data.data);
      updateStats(1);
      clearApiForm();
    } else {
      // Spring Boot returns errors as array from @Valid validation
      const msgs = Array.isArray(data.errors)
          ? data.errors.join(' | ')
          : (data.message || 'Unknown error');
      showMsg('✗ ' + msgs, 'error');
    }
  } catch (err) {
    showMsg('Network error — is the Spring Boot server running on port 8080?', 'error');
    console.error('API Error:', err);
  }
}

// ── DELETE /api/students/{id} → Spring Boot: StudentApiController.deleteStudent() ──

async function deleteStudent(id) {
  if (!confirm('Delete student #' + id + '? This cannot be undone.')) return;

  try {
    const res = await fetch('/api/students/' + id, { method: 'DELETE' });
    const data = await res.json();
    logEntry('DELETE', '/api/students/' + id, res.status, data);

    if (data.success) {
      const row = document.querySelector('.table-row[data-id="' + id + '"]');
      if (row) {
        row.style.transition = 'opacity 0.3s, transform 0.3s';
        row.style.opacity = '0';
        row.style.transform = 'translateX(20px)';
        setTimeout(() => row.remove(), 300);
      }
      updateStats(-1);
    } else {
      alert('Error: ' + data.message);
    }
  } catch (err) {
    alert('Network error. Check the Spring Boot server.');
    console.error('Delete error:', err);
  }
}

// ── Open Edit Modal ───────────────────────────────────────────────

function openEditModal(id) {
  const row = document.querySelector('.table-row[data-id="' + id + '"]');
  if (!row) return;

  document.getElementById('edit_id').value       = id;
  document.getElementById('edit_name').value     = row.cells[1].textContent.trim();
  document.getElementById('edit_email').value    = row.cells[2].textContent.trim();
  document.getElementById('edit_phone').value    = row.cells[3].textContent.trim();
  document.getElementById('edit_activity').value = row.cells[6].textContent.trim();

  const modal = new bootstrap.Modal(document.getElementById('editModal'));
  modal.show();
}

// ── PUT /api/students/{id} → Spring Boot: StudentApiController.updateStudent() ──

async function saveEdit() {
  const id = document.getElementById('edit_id').value;
  const payload = {
    name:     document.getElementById('edit_name').value.trim(),
    email:    document.getElementById('edit_email').value.trim(),
    phone:    document.getElementById('edit_phone').value.trim(),
    activity: document.getElementById('edit_activity').value.trim()
  };

  try {
    const res = await fetch('/api/students/' + id, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });

    const data = await res.json();
    logEntry('PUT', '/api/students/' + id, res.status, data);

    if (data.success) {
      // Update DOM row without page reload
      const row = document.querySelector('.table-row[data-id="' + id + '"]');
      if (row) {
        row.cells[1].innerHTML  = '<strong>' + data.data.name + '</strong>';
        row.cells[2].textContent = data.data.email;
        row.cells[3].textContent = data.data.phone;
        row.cells[6].textContent = data.data.activity;

        // Flash green to show update
        row.style.background = 'rgba(104,211,145,0.12)';
        setTimeout(() => { row.style.background = ''; }, 1200);
      }

      bootstrap.Modal.getInstance(document.getElementById('editModal')).hide();
    } else {
      alert('Update failed: ' + data.message);
    }
  } catch (err) {
    alert('Network error. Check the Spring Boot server.');
    console.error('Update error:', err);
  }
}

// ── Add new row to table without page reload ──────────────────────

function addRowToTable(student) {
  const tbody = document.getElementById('tableBody');
  if (!tbody) return;

  // Remove the "no records" empty-state row if present
  const emptyRow = tbody.querySelector('tr td.empty-state');
  if (emptyRow) emptyRow.closest('tr').remove();

  const padId = String(student.id).padStart(4, '0');
  const tr = document.createElement('tr');
  tr.className = 'table-row';
  tr.dataset.id     = student.id;
  tr.dataset.branch = student.branch;
  tr.dataset.year   = student.year;

  tr.innerHTML = `
    <td><span class="id-badge">#${padId}</span></td>
    <td><strong>${student.name}</strong></td>
    <td class="email-cell">${student.email}</td>
    <td>${student.phone}</td>
    <td><span class="branch-tag">${student.branch}</span></td>
    <td>Year ${student.year}</td>
    <td>${student.activity || 'None'}</td>
    <td class="date-cell">${student.registeredAt}</td>
    <td>
      <button class="action-btn edit-btn"
              onclick="openEditModal(${student.id})">Edit</button>
      <button class="action-btn delete-btn"
              onclick="deleteStudent(${student.id})">Del</button>
    </td>
  `;

  // Animate in
  tr.style.opacity = '0';
  tr.style.transform = 'translateY(-10px)';
  tbody.prepend(tr);

  requestAnimationFrame(() => {
    tr.style.transition = 'opacity 0.4s, transform 0.4s';
    tr.style.opacity = '1';
    tr.style.transform = 'translateY(0)';
  });
}

// ── Update stat counters in hero ──────────────────────────────────

function updateStats(delta) {
  const el = document.getElementById('totalCount');
  if (!el) return;
  const current = parseInt(el.textContent) || 0;
  el.textContent = current + delta;

  const rc = document.getElementById('recordCount');
  if (rc) rc.textContent = (current + delta) + ' records';
}

// ── Clear API form ────────────────────────────────────────────────

function clearApiForm() {
  ['api_name', 'api_email', 'api_phone', 'api_activity', 'api_password'].forEach(id => {
    const el = document.getElementById(id);
    if (el) el.value = '';
  });
  document.getElementById('api_branch').value = '';
  document.getElementById('api_year').value   = '';
}
