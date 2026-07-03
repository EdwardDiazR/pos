
import "./App.css";

function App() {

  const data: unknown[] = fetch("http://localhost:8080/api/v1/sale/14",{method:'GET'}).then((r) => {
    console.log(r.json);
  }).catch((e) => console.log(e));
  


  

  return (
    <main>
      <h2>POS</h2>
    </main>
  );
}

export default App;
