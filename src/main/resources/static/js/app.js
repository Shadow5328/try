const API = '/api';
const token = localStorage.getItem('token');

function authHeaders() {
  return token ? {'Content-Type':'application/json','Authorization':'Bearer '+token} : {'Content-Type':'application/json'};
}

async function login(e) {
  e.preventDefault();
  const payload = {email: email.value, password: password.value};
  const res = await fetch(`${API}/auth/login`, {method:'POST', headers:authHeaders(), body: JSON.stringify(payload)});
  const data = await res.json();
  if (data.token) { localStorage.setItem('token', data.token); window.location='dashboard.html'; }
}

async function signup(e) {
  e.preventDefault();
  const payload = {name: name.value, email: email.value, password: password.value, role: role.value};
  await fetch(`${API}/auth/signup`, {method:'POST', headers:authHeaders(), body: JSON.stringify(payload)});
  window.location='login.html';
}

async function loadDashboard() {
  const res = await fetch(`${API}/dashboard/summary`, {headers: authHeaders()});
  const d = await res.json();
  ['totalProducts','lowStockItems','pendingReceipts','pendingDeliveries','scheduledTransfers'].forEach(k=>{
    const el = document.getElementById(k); if(el) el.textContent = d[k] ?? 0;
  });
}

async function loadProducts() {
  const res = await fetch(`${API}/products`, {headers:authHeaders()});
  const data = await res.json();
  const tbody = document.querySelector('#productsTable tbody');
  if (!tbody) return;
  tbody.innerHTML = '';
  (data.content || []).forEach(p => tbody.innerHTML += `<tr><td>${p.id}</td><td>${p.name}</td><td>${p.sku}</td><td>${p.category}</td><td>${p.reorderLevel}</td></tr>`);
}

async function addProduct(e){
  e.preventDefault();
  const payload = {name:pname.value, sku:sku.value, category:category.value, unitOfMeasure:uom.value, reorderLevel:Number(reorderLevel.value)};
  await fetch(`${API}/products`, {method:'POST', headers:authHeaders(), body: JSON.stringify(payload)});
  e.target.reset();
  loadProducts();
}

async function validateReceipt(id){
  await fetch(`${API}/receipts/${id}/validate`, {method:'POST', headers:authHeaders()});
  alert('Receipt validated');
}

async function validateDelivery(id){
  await fetch(`${API}/deliveries/${id}/validate`, {method:'POST', headers:authHeaders()});
  alert('Delivery validated');
}

function logout(){ localStorage.removeItem('token'); window.location='login.html'; }
