
setTimeout(function() {
    location.reload();
}, 600000);

let allProducts = [];
let filteredProducts = [];

document.addEventListener('DOMContentLoaded', () => {
  requireAuth();
  loadProducts();

const searchInput = document.getElementById('searchInput');
  if (searchInput) {
    searchInput.addEventListener('input', (e) => {
      filterProducts(e.target.value);
    });
    }

  // Logout button
  const logoutBtn = document.getElementById('logoutBtn');
  if (logoutBtn) logoutBtn.addEventListener('click', logout);
});


async function loadProducts() {
  const grid    = document.getElementById('productsGrid');
  const counter = document.getElementById('productCount');

  showSkeletons(grid);

  try {
    const res = await apiFetch('/products');

    if (!res.ok) throw new Error(`Server returned ${res.status}`);

    const products = await res.json();

    allProducts = products;
    filteredProducts = products;

    if (!Array.isArray(products) || products.length === 0) {
      showEmpty(grid);
      if (counter) counter.textContent = '0';
      return;
    }

    if (counter) counter.textContent = products.length;
    renderProducts(grid, filteredProducts);

  } catch (err) {
    showError(grid, err.message);
    console.error('[products.js] loadProducts error:', err);
  }
}

function filterProducts(query) {
  const grid = document.getElementById('productsGrid');
  const counter = document.getElementById('productCount');

  const q = query.toLowerCase();

  filteredProducts = allProducts.filter(product => {
    const name = (product.productName || '').toLowerCase();
    const location = (product.location || '').toLowerCase();

    return name.includes(q) || location.includes(q);
  });

  // Update UI
  renderProducts(grid, filteredProducts);

  if (counter) counter.textContent = filteredProducts.length;
}

function renderProducts(container, products) {
  container.innerHTML = '';
  products.forEach((product, index) => {
    const card = buildProductCard(product, index);
    container.appendChild(card);
  });
}

function buildProductCard(product, index) {
  const {
    productID,
    productName   = 'Unnamed Product',
    productPrice,
    productRating,
    time,
    views,
    imgUrl,
  } = product;

  const card = document.createElement('a');
  card.className = 'product-card';
  card.style.animationDelay = `${index * 50}ms`;
  card.href = `product.html?id=${productID}`;
  card.setAttribute('role', 'link');
  card.setAttribute('tabindex', '0');
  card.setAttribute('aria-label', `View ${productName}`);

  card.innerHTML = `
    <div class="card-image-wrap">
      <img
        src="${escapeHtml(imgUrl || '')}"
        alt="${escapeHtml(productName)}"
        loading="lazy"
        onerror="this.src='data:image/svg+xml,<svg xmlns=%22http://www.w3.org/2000/svg%22 viewBox=%220 0 400 300%22><rect fill=%22%231a1a1f%22 width=%22400%22 height=%22300%22/><text fill=%22%233d3d4d%22 font-family=%22monospace%22 font-size=%2214%22 x=%2250%25%22 y=%2250%25%22 text-anchor=%22middle%22 dominant-baseline=%22middle%22>NO IMAGE</text></svg>'"
      />
      ${views ? `<span class="card-badge">${formatViews(views)}</span>` : ''}
    </div>
    <div class="card-body">
      <div class="card-name">${escapeHtml(productName)}</div>
      <div class="card-price">${formatPrice(productPrice)}</div>
      <div class="card-meta">
        <div class="card-rating">
          <div class="stars">${renderStars(productRating)}</div>
          <span>${productRating != null ? Number(productRating).toFixed(1) : 'N/A'}</span>
        </div>
       <div class="card-views">${time}</div>
      </div>
    </div>
  `;

  return card;
}

function showSkeletons(container, count = 8) {
  container.className = 'skeleton-grid';
  container.innerHTML = Array.from({ length: count }).map(() => `
    <div class="skeleton-card">
      <div class="skeleton-img"></div>
      <div class="skeleton-body">
        <div class="skeleton-line medium"></div>
        <div class="skeleton-line short"></div>
        <div class="skeleton-line" style="width:40%"></div>
      </div>
    </div>
  `).join('');
}

function showEmpty(container) {
  container.className = '';
  container.innerHTML = `
    <div class="empty-state">
      <div class="empty-state-icon">📭</div>
      <h3>No products found</h3>
      <p>The crawler hasn't indexed any products yet.</p>
    </div>
  `;
}

function showError(container, message) {
  container.className = '';
  container.innerHTML = `
    <div class="empty-state">
      <div class="empty-state-icon">⚠</div>
      <h3>Failed to load products</h3>
      <p>${escapeHtml(message)}</p>
    </div>
  `;
}


function renderStars(rating) {
  const score  = parseFloat(rating) || 0;
  const filled = Math.round(score);
  return Array.from({ length: 5 }).map((_, i) =>
    `<span class="star ${i < filled ? 'filled' : 'empty'}">★</span>`
  ).join('');
}

function formatPrice(price) {
  if (price == null) return 'N/A';
  const num = parseFloat(price);
  if (isNaN(num)) return String(price);
  return new Intl.NumberFormat('fr-CM', {
    style: 'currency', currency: 'XAF', maximumFractionDigits: 2,
  }).format(num);
}

function formatViews(views) {
  if (views == null) return '—';
  const n = parseInt(views, 11);
  if (isNaN(n)) return views;
  if (n >= 1_000_000) return `${(n / 1_000_000).toFixed(1)}M`;
  if (n >= 1_000)     return `${(n / 1_000).toFixed(1)}K`;
  return n.toLocaleString();
}

function escapeHtml(str) {
  return String(str ?? '')
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;')
    .replace(/"/g, '&quot;')
    .replace(/'/g, '&#39;');
}
