const worker = new Worker(URL.createObjectURL(new Blob(["onmessage = () => ..."])));
