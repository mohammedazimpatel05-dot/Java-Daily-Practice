performance.mark("start");

setTimeout(() => {
  performance.mark("end");
  
  // Measure the duration between the two marks
  const measure = performance.measure("timer", "start", "end");
  console.log(`Elapsed time: ${measure.duration}ms`);
}, 1000);
