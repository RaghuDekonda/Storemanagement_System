const session = Auth.requireLogin();

if (session) {
  document.getElementById('usernameText').textContent = session.username;
  document.getElementById('stampRoleText').textContent = ROLE_LABELS[session.role] || session.role;

  const myActions = actionsForRole(session.role);
  document.getElementById('actionCount').innerHTML =
    `<b>${myActions.length}</b> action${myActions.length === 1 ? '' : 's'} available`;

  renderActions(myActions);
}

document.getElementById('logoutBtn').addEventListener('click', () => {
  Auth.clear();
  window.location.href = 'index.html';
});

function renderActions(actionList) {
  const container = document.getElementById('actionsContainer');
  container.innerHTML = '';

  if (actionList.length === 0) {
    container.innerHTML = '<p class="empty-note">No actions are available for this role.</p>';
    return;
  }

  const categories = [...new Set(actionList.map(a => a.category))];

  categories.forEach(cat => {
    const block = document.createElement('div');
    block.className = 'category-block';

    const heading = document.createElement('div');
    heading.className = 'category-heading';
    heading.textContent = cat;
    block.appendChild(heading);

    const grid = document.createElement('div');
    grid.className = 'action-grid';

    actionList.filter(a => a.category === cat).forEach(action => {
      grid.appendChild(buildActionCard(action));
    });

    block.appendChild(grid);
    container.appendChild(block);
  });
}

function buildActionCard(action) {
  const card = document.createElement('div');
  card.className = 'action-card';
  card.innerHTML = `
    <div class="action-card-top">
      <span class="action-name">${action.label}</span>
      <span class="method-tag ${action.method}">${action.method}</span>
    </div>
    <div class="action-path">${action.path}</div>
    <div class="action-desc">${action.desc}</div>
    <button class="action-run-btn">Run</button>
  `;
  card.querySelector('.action-run-btn').addEventListener('click', () => openModal(action));
  return card;
}

// ---------------- Modal / run flow ----------------

const overlay = document.getElementById('overlay');
let currentAction = null;

document.getElementById('modalClose').addEventListener('click', closeModal);
overlay.addEventListener('click', (e) => { if (e.target === overlay) closeModal(); });

function openModal(action) {
  currentAction = action;
  document.getElementById('modalTitle').textContent = action.label;
  document.getElementById('modalPath').textContent = `${action.method} ${action.path}`;

  const paramsWrap = document.getElementById('modalParams');
  paramsWrap.innerHTML = '';
  (action.params || []).forEach(p => {
    const field = document.createElement('div');
    field.className = 'field';
    field.innerHTML = `<label>${p.label}</label><input type="text" data-param="${p.name}" />`;
    paramsWrap.appendChild(field);
  });

  const bodyWrap = document.getElementById('modalBodyField');
  bodyWrap.innerHTML = '';
  if (action.body) {
    const field = document.createElement('div');
    field.className = 'field';
    field.innerHTML = `<label>Request body (JSON)</label>
      <textarea id="bodyInput" rows="6" placeholder='${action.bodyPlaceholder || '{}'}'></textarea>
      <p class="field-hint">Sent as-is as the JSON request body.</p>`;
    bodyWrap.appendChild(field);
  }

  document.getElementById('resultPanel').style.display = 'none';
  overlay.classList.add('open');
}

function closeModal() {
  overlay.classList.remove('open');
  currentAction = null;
}

document.getElementById('modalRunBtn').addEventListener('click', async () => {
  if (!currentAction) return;
  const runBtn = document.getElementById('modalRunBtn');
  const resultPanel = document.getElementById('resultPanel');
  const resultStatus = document.getElementById('resultStatus');
  const resultBody = document.getElementById('resultBody');

  // Substitute path params
  let path = currentAction.path;
  const paramInputs = document.querySelectorAll('[data-param]');
  for (const input of paramInputs) {
    const name = input.dataset.param;
    const value = input.value.trim();
    if (!value) {
      alert(`Please provide a value for "${name}".`);
      return;
    }
    path = path.replace(`{${name}}`, encodeURIComponent(value));
  }

  // Parse body if present
  let body;
  if (currentAction.body) {
    const raw = document.getElementById('bodyInput').value.trim();
    if (raw) {
      try {
        body = JSON.parse(raw);
      } catch {
        alert('Request body is not valid JSON.');
        return;
      }
    } else {
      body = {};
    }
  }

  runBtn.disabled = true;
  runBtn.textContent = 'Running…';
  resultPanel.style.display = 'none';

  try {
    const { ok, status, data } = await callApi(currentAction.method, path, body);

    resultStatus.textContent = `Status ${status}`;
    resultStatus.className = 'result-status ' + (ok ? 'ok' : 'err');
    resultBody.textContent = typeof data === 'string' ? data : JSON.stringify(data, null, 2);
    resultPanel.style.display = 'block';

    if (status === 403) {
      resultBody.textContent += '\n\n(403 means your account does not actually hold the role required for this endpoint, regardless of what was selected at login.)';
    }
  } catch (err) {
    resultStatus.textContent = 'Network error';
    resultStatus.className = 'result-status err';
    resultBody.textContent = String(err);
    resultPanel.style.display = 'block';
  } finally {
    runBtn.disabled = false;
    runBtn.textContent = 'Run';
  }
});