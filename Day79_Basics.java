const bc = new BroadcastChannel("test_channel");

bc.onmessage = (e) => {
  console.log(e.data);
};

// Example of sending a message from another tab/frame on the same origin:
// bc.postMessage("Hello from another tab!");
