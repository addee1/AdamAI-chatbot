// Generate or reuse a session ID
let sessionId = sessionStorage.getItem('chatSessionId');
if (!sessionId) {
  sessionId = 'session-' + Date.now() + '-' + Math.random().toString(36).slice(2, 9);
  sessionStorage.setItem('chatSessionId', sessionId);
}

// Stores selected AI personality
let selectedPersonality = null;

const chips = document.querySelectorAll('.chip');
const form = document.getElementById('chatForm');
const input = document.getElementById('messageInput');
const chat = document.getElementById('chat');
const hero = document.getElementById('hero');

// Handle personality selection
chips.forEach(chip => {
  chip.addEventListener('click', () => {
    chips.forEach(c => c.classList.remove('active'));
    chip.classList.add('active');
    selectedPersonality = chip.dataset.personality;
  });
});

// Add message bubble
function addMessage(role, content, isLoading = false) {
  const div = document.createElement('div');
  div.className = `msg ${role}` + (isLoading ? ' loading' : '');
  div.textContent = content;
  chat.appendChild(div);
  chat.scrollTop = chat.scrollHeight;
  return div;
}

// Send message
form.addEventListener('submit', async (e) => {
  e.preventDefault();
  const message = input.value.trim();
  if (!message) return;

  if (!selectedPersonality) {
    alert('Please select a personality first.');
    return;
  }

  hero.classList.add('hidden');
  addMessage('user', message);
  input.value = '';

  const loadingMsg = addMessage('assistant', 'Thinking...', true);

  try {
    const res = await fetch('/api/v1/chat', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        message: message,
        personality: selectedPersonality,
        sessionId: sessionId
      })
    });

    if (!res.ok) throw new Error('Server error: ' + res.status);

    const data = await res.json();
    loadingMsg.classList.remove('loading');
    loadingMsg.textContent = data.reply;
  } catch (err) {
    loadingMsg.classList.remove('loading');
    loadingMsg.textContent = '⚠️ Failed to fetch response: ' + err.message;
  }
});
