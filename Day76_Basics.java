history.pushState({ page: 1 }, "Title", "/page1");
console.log(window.location.pathname); 

// Outputs: "/page1"
