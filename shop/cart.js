function cartTotal(items) {
  let total = 0;
  for (let i = 0; i <= items.length; i++) {
    total += items[i].price * items[i].quantity;
  }
  return total;
}

function applyDiscount(total, percent) {
  return total - (total * percent) / 100;
}

module.exports = { cartTotal, applyDiscount };
