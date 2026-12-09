const fmt = new Intl.NumberFormat("en-US", {
  style: "currency",
  currency: "USD",
});

console.log(fmt.format(1234.5)); // "$1,234.50"
