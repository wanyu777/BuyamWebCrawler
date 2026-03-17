

document.addEventListener('DOMContentLoaded', () => {
  requireAuth();
  loadProduct();

  const logoutBtn = document.getElementById('logoutBtn');
  if (logoutBtn) logoutBtn.addEventListener('click', logout);
});


async function loadProduct() {
  const id = getProductIdFromUrl();

  if (!id) {
    showDetailError('No product ID specified in the URL.');
    return;
  }

  try {
    const res = await apiFetch(`/products/${id}`);

    if (res.status === 404) {
      showDetailError(`Product #${id} was not found.`);
      return;
    }
    if (!res.ok) throw new Error(`Server returned ${res.status}`);

    const product = await res.json();
    renderProduct(product);

  } catch (err) {
    showDetailError(err.message);
    console.error('[product.js] loadProduct error:', err);
  }
}


function renderProduct(p) {
  const {
    productID,
    productName     = 'Unnamed Product',
    productPrice,
    productRating,
    views,
    imgUrl,
    vendorName,
    location,
    description,
    crawledAt,
  } = p;

  // Update <title>
  document.title = `${productName} — WebCrawler`;

  // Product image
  const img = document.getElementById('productImage');
  if (img) {
    img.src  = imgUrl || '';
    img.alt  = productName;
    img.onerror = () => {
      img.src = 'data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 400 400"><rect fill="%231a1a1f" width="400" height="400"/><text fill="%233d3d4d" font-family="monospace" font-size="14" x="50%" y="50%" text-anchor="middle" dominant-baseline="middle">NO IMAGE</text></svg>';
    };
  }

  setText('productName',        productName);
  setText('productTitle',       productName);
  setText('productPrice',       formatPrice(productPrice));
  setText('productRatingValue', productRating != null ? `${Number(productRating).toFixed(1)}` : 'N/A');
  setText('productViews',       views  != null ? formatViews(views) + ' views' : '—');
  setText('productVendor',      vendorName    || '—');
  setText('productLocation',    location      || '—');
  setText('productDescription', description   || 'No description available.');
  setText('productCrawledAt',   formatDate(crawledAt));
  // Stars
  const starsEl = document.getElementById('productStars');
  if (starsEl) starsEl.innerHTML = renderStars(productRating);

  // Show content, hide loader
  toggleVisibility('loadingState',  false);
  toggleVisibility('productDetail', true);
}


function showDetailError(message) {
  toggleVisibility('loadingState', false);
  toggleVisibility('productDetail', false);
  const errEl = document.getElementById('errorState');
  if (errEl) {
    errEl.classList.remove('hidden');
    const msgEl = errEl.querySelector('.error-message');
    if (msgEl) msgEl.textContent = message;
  }
}


function getProductIdFromUrl() {
  const params = new URLSearchParams(window.location.search);
  return params.get('id');
}

function setText(id, value) {
  const el = document.getElementById(id);
  if (el) el.textContent = value ?? '';
}

function toggleVisibility(id, visible) {
  const el = document.getElementById(id);
  if (!el) return;
  if (visible) {
    el.classList.remove('hidden');
  } else {
    el.classList.add('hidden');
  }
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
  const n = parseInt(views, 10);
  if (isNaN(n)) return views;
  if (n >= 1_000_000) return `${(n / 1_000_000).toFixed(1)}M`;
  if (n >= 1_000)     return `${(n / 1_000).toFixed(1)}K`;
  return n.toLocaleString();
}

function formatDate(dateStr) {
  if (!dateStr) return '—';
  try {
    return new Intl.DateTimeFormat('fr-CM', {
      year: 'numeric', month: 'short', day: 'numeric',
      hour: '2-digit', minute: '2-digit',
    }).format(new Date(dateStr));
  } catch {
    return dateStr;
  }
}

function escapeHtml(str) {
  return String(str ?? '')
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;')
    .replace(/"/g, '&quot;')
    .replace(/'/g, '&#39;');
}
