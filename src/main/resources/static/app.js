const list = document.getElementById('list');
const form = document.getElementById('form');

async function load() {
  const res = await fetch('/api/messages');
  const messages = await res.json();
  list.innerHTML = '';
  for (const m of messages) {
    const li = document.createElement('li');
    const name = document.createElement('strong');
    name.textContent = m.author;
    const date = document.createElement('small');
    date.textContent = new Date(m.createdAt).toLocaleString('ar');
    const text = document.createElement('p');
    text.textContent = m.content;
    const del = document.createElement('button');
    del.className = 'del';
    del.textContent = '✕';
    del.onclick = async () => {
      await fetch('/api/messages/' + m.id, { method: 'DELETE' });
      load();
    };
    li.append(del, name, date, text);
    list.append(li);
  }
}

form.addEventListener('submit', async (e) => {
  e.preventDefault();
  const body = {
    author: document.getElementById('author').value,
    content: document.getElementById('content').value,
  };
  const res = await fetch('/api/messages', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body),
  });
  if (res.ok) {
    document.getElementById('content').value = '';
    load();
  } else {
    alert('تعذّر الإرسال');
  }
});

load();
