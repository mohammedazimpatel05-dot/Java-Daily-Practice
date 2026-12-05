// 1. Open (or create) the database named "Test" with version 1
const request = indexedDB.open("Test", 1);

// 2. Handle database setup/schema updates (runs when created or version increases)
request.onupgradeneeded = (e) => {
  const db = e.target.result;

  // Create an object store (similar to a table) if it doesn't exist yet
  if (!db.objectStoreNames.contains("items")) {
    db.createObjectStore("items", { keyPath: "id", autoIncrement: true });
  }
};

// 3. Handle successful connection
request.onsuccess = (e) => {
  const db = e.target.result;
  console.log("Database opened successfully:", db);
};

// 4. Handle errors
request.onerror = (e) => {
  console.error("Database error:", e.target.error);
};
