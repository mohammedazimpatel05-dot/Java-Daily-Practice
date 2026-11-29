// 1. Allow dropping by preventing the browser's default behavior
document.body.addEventListener("dragover", e => e.preventDefault());

// 2. Handle the actual drop
document.body.addEventListener("drop", e => {
  e.preventDefault(); // Prevents the browser from opening the dropped file

  // Access dropped files
  const files = e.dataTransfer.files;
  if (files.length > 0) {
    console.log("Dropped files:", files);
  }

  // Or access dragged text/data
  const textData = e.dataTransfer.getData("text");
  if (textData) {
    console.log("Dropped text:", textData);
  }
});
