// Dummy Products
const products = [
    {title: "Gold Necklace", description: "Elegant design with premium gold.", image: "/images/product1.jpg"},
    {title: "Diamond Ring", description: "Sparkling diamond ring for special moments.", image: "/images/product2.jpg"},
    {title: "Silver Bracelet", description: "Handcrafted silver bracelet.", image: "/images/product3.jpg"}
];

// Dummy Services
const services = [
    {title: "Custom Jewellery", description: "Design your own jewellery.", image: "/images/service1.jpg"},
    {title: "Repair Services", description: "Expert repair and polishing.", image: "/images/service2.jpg"},
    {title: "Valuation", description: "Get your jewellery valued professionally.", image: "/images/service3.jpg"}
];

// Dummy Reviews
const reviews = [
    {name: "Alice", review: "Excellent service and beautiful designs!"},
    {name: "Bob", review: "Loved the ring, perfect for my wife."},
    {name: "Charlie", review: "Professional and trustworthy."}
];

// Render products
const productContainer = document.getElementById('product-container');
products.forEach(p => {
    const card = document.createElement('div');
    card.classList.add('product-card');
    card.innerHTML = `
        <img src="${p.image}" alt="${p.title}">
        <h3>${p.title}</h3>
        <p>${p.description}</p>
    `;
    productContainer.appendChild(card);
});

// Render services
const serviceContainer = document.getElementById('service-container');
services.forEach(s => {
    const card = document.createElement('div');
    card.classList.add('service-card');
    card.innerHTML = `
        <img src="${s.image}" alt="${s.title}">
        <h3>${s.title}</h3>
        <p>${s.description}</p>
    `;
    serviceContainer.appendChild(card);
});

// Render reviews
const reviewContainer = document.getElementById('review-container');
reviews.forEach(r => {
    const card = document.createElement('div');
    card.classList.add('review-card');
    card.innerHTML = `
        <h4>${r.name}</h4>
        <p>${r.review}</p>
    `;
    reviewContainer.appendChild(card);
});