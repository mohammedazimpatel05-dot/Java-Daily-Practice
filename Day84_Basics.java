const EventEmitter = require("events");
const emitter = new EventEmitter();

// 1. Register an event listener
emitter.on("greet", (name) => {
  console.log(`Hello, ${name}!`);
});

// 2. Emit (trigger) the event
emitter.emit("greet", "World"); 

// Output: Hello, World!
