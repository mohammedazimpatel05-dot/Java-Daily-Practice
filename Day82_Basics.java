const fs = require("fs");

// Write "Hello Node" synchronously to test.txt
fs.writeFileSync("test.txt", "Hello Node");

// Confirm the file was written
console.log("File written successfully!");
