document.getElementById('loginForm').addEventListener('submit', async (e) => {
  e.preventDefault();

  const username = document.getElementById('username').value.trim();
  const password = document.getElementById('password').value;
  const role = document.getElementById('role').value;
  const errorBox = document.getElementById('loginError');
  const btn = document.getElementById('loginBtn');

  errorBox.style.display = 'none';

  if (!username || !password || !role) return;

  btn.disabled = true;
  btn.textContent = 'Signing in…';

  // Save credentials first so callApi can use them, then verify with a
  // lightweight call every role is allowed to make (GET /product/desk/all).
  Auth.save({ username, password, role });

  try {
    const { ok, status } = await callApi('GET', '/product/desk/all');

    if (status === 401) {
      Auth.clear();
      errorBox.textContent = 'Incorrect username or password.';
      errorBox.style.display = 'block';
      return;
    }

    if (!ok && status !== 403) {
      // 403 here would be unusual since all roles can hit this endpoint,
      // but don't hard-block login on unexpected statuses — just warn.
      Auth.clear();
      errorBox.textContent = `Sign-in check failed (status ${status}). Confirm the backend is running.`;
      errorBox.style.display = 'block';
      return;
    }

    window.location.href = 'dashboard.html';
  } catch (err) {
    Auth.clear();
    errorBox.textContent = 'Could not reach the server. Confirm the backend is running on this origin.';
    errorBox.style.display = 'block';
  } finally {
    btn.disabled = false;
    btn.textContent = 'Sign in';
  }
});
